import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

final class ServerBotPersistence {
    private static final File BOT_DIRECTORY = new File("./Data/bots");

    private ServerBotPersistence() {
    }

    static PlayerAutoSave snapshot(ServerBot bot) {
        PlayerAutoSave saved = new PlayerAutoSave(bot);
        saved.playerItem = copy(bot.playerItems);
        saved.playerItemN = copy(bot.playerItemsN);
        saved.playerEquipment = copy(bot.playerEquipment);
        saved.playerEquipmentN = copy(bot.playerEquipmentN);
        saved.bankItems = copy(bot.bankItems);
        saved.bankItemsN = copy(bot.bankItemsN);
        saved.playerLevel = copy(bot.playerLevel);
        saved.playerXP = copy(bot.playerXP);
        saved.currentHealth = bot.currentHealth;
        saved.maxHealth = bot.maxHealth;
        return saved;
    }

    static PlayerAutoSave load(int botNumber) {
        return load(BOT_DIRECTORY, botNumber);
    }

    static PlayerAutoSave load(File directory, int botNumber) {
        if (directory == null || botNumber < 1 || botNumber > ServerBot.COUNT) {
            return null;
        }

        File file = saveFile(directory, botNumber);
        if (!file.isFile()) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            Object value = input.readObject();
            return value instanceof PlayerAutoSave ? (PlayerAutoSave) value : null;
        } catch (Exception e) {
            System.err.println("Unable to load server bot " + botNumber + " save: " + e.getMessage());
            return null;
        }
    }

    static boolean save(int botNumber, PlayerAutoSave saved) {
        return save(BOT_DIRECTORY, botNumber, saved);
    }

    static synchronized boolean save(File directory, int botNumber, PlayerAutoSave saved) {
        if (directory == null || saved == null || botNumber < 1 || botNumber > ServerBot.COUNT) {
            return false;
        }

        File temporary = new File(directory, fileName(botNumber) + ".tmp");
        File destination = saveFile(directory, botNumber);
        try {
            Files.createDirectories(directory.toPath());
            try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(temporary))) {
                output.writeObject(saved);
            }
            try {
                Files.move(temporary.toPath(), destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (Exception e) {
            System.err.println("Unable to save server bot " + botNumber + ": " + e.getMessage());
            try {
                Files.deleteIfExists(temporary.toPath());
            } catch (Exception ignored) {
            }
            return false;
        }
    }

    private static File saveFile(File directory, int botNumber) {
        return new File(directory, fileName(botNumber));
    }

    private static String fileName(int botNumber) {
        return String.format("bot-%02d.dat", botNumber);
    }

    private static int[] copy(int[] source) {
        return source == null ? null : source.clone();
    }

    private static long[] copy(long[] source) {
        return source == null ? null : source.clone();
    }
}