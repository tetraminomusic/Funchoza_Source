package muzlo_vidosi;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class VideoPlayer {

    public static void playVideo(String videoPath, Runnable onVideoFinished) {
        System.out.println("Попытка воспроизвести видео: " + videoPath);

        // Сначала пробуем найти файл относительно JAR/рабочей директории
        File videoFile = findVideoFile(videoPath);

        if (videoFile != null && videoFile.exists()) {
            System.out.println("Видео найдено: " + videoFile.getAbsolutePath());
            playVideoFromFile(videoFile.getAbsolutePath(), onVideoFinished);
        } else {
            // Если файл не найден, пробуем из ресурсов JAR
            System.out.println("Видео не найдено как файл, пробуем из ресурсов JAR...");
            playVideoFromJar(videoPath, onVideoFinished);
        }
    }

    private static File findVideoFile(String videoPath) {
        // Пробуем разные расположения

        // 1. Рядом с JAR файлом
        File jarDir = getJarDirectory();
        if (jarDir != null) {
            File file = new File(jarDir, videoPath);
            if (file.exists()) return file;
        }

        // 2. Текущая рабочая директория
        File currentDir = new File(videoPath);
        if (currentDir.exists()) return currentDir;

        // 3. В папке проекта (для запуска из IDE)
        File projectDir = new File("src/main/resources/" + videoPath);
        if (projectDir.exists()) return projectDir;

        // 4. Прямой путь
        File directPath = new File(videoPath);
        if (directPath.exists()) return directPath;

        return null;
    }

    private static File getJarDirectory() {
        try {
            String path = VideoPlayer.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI().getPath();
            File jarFile = new File(path);
            return jarFile.getParentFile();
        } catch (Exception e) {
            return new File("."); // Текущая директория
        }
    }

    public static void playVideoFromJar(String resourcePath, Runnable onVideoFinished) {
        try {
            System.out.println("Поиск видео в ресурсах JAR: " + resourcePath);

            // Нормализуем путь
            String normalizedPath = resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath;

            InputStream videoStream = VideoPlayer.class.getResourceAsStream(normalizedPath);

            if (videoStream == null) {
                System.err.println("Видео не найдено в ресурсах JAR: " + normalizedPath);
                System.out.println("Проверьте:");
                System.out.println("   - Правильность пути к видео");
                System.out.println("   - Наличие видео в папке resources");
                System.out.println("   - Включение ресурсов в сборку (pom.xml/build.gradle)");

                if (onVideoFinished != null) {
                    onVideoFinished.run();
                }
                return;
            }

            // Создаем временный файл
            File tempVideoFile = createTempVideoFile(videoStream, getFileName(resourcePath));
            videoStream.close();

            if (tempVideoFile == null) {
                System.err.println("Не удалось создать временный файл для видео");
                if (onVideoFinished != null) {
                    onVideoFinished.run();
                }
                return;
            }

            System.out.println("Видео извлечено из JAR во временный файл");
            System.out.println("Файл: " + tempVideoFile.getAbsolutePath());
            System.out.println("Размер: " + tempVideoFile.length() + " байт");

            // Запускаем видео из временного файла
            playVideoFromFile(tempVideoFile.getAbsolutePath(), onVideoFinished);

        } catch (IOException e) {
            System.err.println("Ошибка при работе с видео из JAR: " + e.getMessage());
            if (onVideoFinished != null) {
                onVideoFinished.run();
            }
        }
    }

    private static File createTempVideoFile(InputStream inputStream, String fileName) {
        try {
            // Создаем временный файл с правильным расширением
            String extension = getFileExtension(fileName);
            File tempFile = File.createTempFile("video_", "." + extension);
            tempFile.deleteOnExit(); // Удалить при выходе из JVM

            // Копируем данные из InputStream в файл
            Files.copy(inputStream, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            return tempFile;
        } catch (IOException e) {
            System.err.println("Ошибка создания временного файла: " + e.getMessage());
            return null;
        }
    }

    private static String getFileName(String resourcePath) {
        // Извлекаем имя файла из пути
        String[] parts = resourcePath.split("/");
        return parts[parts.length - 1];
    }

    private static String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            return fileName.substring(lastDotIndex + 1);
        }
        return "mp4"; // расширение по умолчанию
    }

    public static void playVideoFromFile(String filePath, Runnable onVideoFinished) {
        try {
            File videoFile = new File(filePath);

            if (!videoFile.exists()) {
                System.err.println("Видео файл не найден: " + filePath);
                if (onVideoFinished != null) {
                    onVideoFinished.run();
                }
                return;
            }

            System.out.println("🎬 Запуск видео через системный плеер...");

            String os = System.getProperty("os.name").toLowerCase();
            Process process;

            if (os.contains("win")) {
                // Windows
                process = Runtime.getRuntime().exec(new String[]{
                        "cmd", "/c", "start", "\"\"", "\"" + videoFile.getAbsolutePath() + "\""
                });
                System.out.println("Используется Windows Media Player");
            } else if (os.contains("mac")) {
                // Mac OS
                process = Runtime.getRuntime().exec(new String[]{
                        "open", videoFile.getAbsolutePath()
                });
                System.out.println("Используется QuickTime Player");
            } else {
                // Linux и другие Unix-системы
                process = Runtime.getRuntime().exec(new String[]{
                        "xdg-open", videoFile.getAbsolutePath()
                });
                System.out.println("Используется системный плеер");
            }

            Thread monitorThread = new Thread(() -> {
                try {
                    int exitCode = process.waitFor();
                    System.out.println("Воспроизведение видео завершено");

                    // Удаляем временный файл если он был создан из JAR
                    if (filePath.contains("temp") && filePath.contains("video_")) {
                        boolean deleted = videoFile.delete();
                        if (deleted) {
                            System.out.println("🗑Временный файл удален");
                        }
                    }

                    if (onVideoFinished != null) {
                        onVideoFinished.run();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Мониторинг видео прерван");
                }
            });
            monitorThread.setDaemon(true);
            monitorThread.start();

        } catch (IOException e) {
            System.err.println("Ошибка при запуске видео: " + e.getMessage());
            System.out.println("Убедитесь, что в системе установлен видеоплеер");

            if (onVideoFinished != null) {
                onVideoFinished.run();
            }
        }
    }

    public static void playVideo(String videoPath) {
        playVideo(videoPath, null);
    }
}