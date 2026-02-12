import java.io.*;

public class GameInstaller {
    private static final String BASE_PATH = "C:/Games";
    private static final String[] DIRECTORIES = {
            "src",
            "src/main",
            "src/test",
            "res",
            "res/drawables",
            "res/vectors",
            "res/icons",
            "savegames",
            "temp"
    };

    private static final String[] FILES = {
            "src/main/Main.java",
            "src/main/Utils.java",
            "temp/temp.txt"
    };

    public static void main(String[] args) {
        StringBuilder log = new StringBuilder();
        log.append("Начало установки: ").append(BASE_PATH).append("\n");

        File baseDir = new File(BASE_PATH);
        if (!baseDir.exists()) {
            boolean created = baseDir.mkdir();
            if (created) {
                log.append("Создана папка: ").append(BASE_PATH).append("\n");
            } else {
                log.append("Ошибка: не удалось создать папку ").append(BASE_PATH).append("\n");
                writeLogToFile(log, baseDir);
                return;
            }
        } else {
            log.append("Папка существует: ").append(BASE_PATH).append("\n");
        }

        for (String dirPath : DIRECTORIES) {
            File dir = new File(baseDir, dirPath);
            if (!dir.exists()) {
                boolean created = dir.mkdir();
                if (created) {
                    log.append("Создана директория: ").append(dir.getPath()).append("\n");
                } else {
                    log.append("Ошибка: не удалось создать директорию ").append(dir.getPath()).append("\n");
                }
            } else {
                log.append("Директория существует: ").append(dir.getPath()).append("\n");
            }
        }

        for (String filePath : FILES) {
            File file = new File(baseDir, filePath);
            try {
                if (!file.exists()) {
                    boolean created = file.createNewFile();
                    if (created) {
                        log.append("Создан файл: ").append(file.getPath()).append("\n");
                    } else {
                        log.append("Ошибка: не удалось создать файл ").append(file.getPath()).append("\n");
                    }
                } else {
                    log.append("Файл существует: ").append(file.getPath()).append("\n");
                }
            } catch (IOException e) {
                log.append("Ошибка при создании файла ").append(file.getPath())
                        .append(": ").append(e.getMessage()).append("\n");
            }
        }

        writeLogToFile(log, baseDir);

        System.out.println("Установка завершена. Лог записан в temp.txt.");
    }

    private static void writeLogToFile(StringBuilder log, File baseDir) {
        File logFile = new File(baseDir, "temp/temp.txt");
        try (FileWriter writer = new FileWriter(logFile)) {
            writer.write(log.toString());
        } catch (IOException e) {
            System.err.println("Ошибка при записи лога в файл: " + e.getMessage());
        }
    }
}