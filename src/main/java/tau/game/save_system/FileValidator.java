package tau.game.save_system;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.CRC32;

public class FileValidator {
    private static final String SIGNATURE = "GAME_SAVE_V1";
    private static final int SUPPORTED_VERSION = 1;

    public static boolean validate(String fileName) {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName), StandardCharsets.UTF_8)) {
            if (!validateSignature(reader)) {
                return false;
            }
            if (!validateVersion(reader)) {
                return false;
            }

            long expectedChecksum = Long.parseLong(reader.readLine());

            StringBuilder json = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                if (!json.isEmpty()) {
                    json.append('\n');
                }

                json.append(line);
            }

            return validateChecksum(json.toString(), expectedChecksum);
        } catch (IOException | NumberFormatException e) {
            return false;
        }
    }

    private static boolean validateSignature(BufferedReader reader) throws IOException {
        return SIGNATURE.equals(reader.readLine());
    }

    private static boolean validateVersion(BufferedReader reader) throws IOException {
        int version = Integer.parseInt(reader.readLine());
        return version == SUPPORTED_VERSION;
    }

    private static boolean validateChecksum(String json, long expectedChecksum) {
        long actualChecksum = calculateChecksum(json);

        System.out.println("Expected: " + expectedChecksum);
        System.out.println("Actual: " + actualChecksum);

        return actualChecksum == expectedChecksum;
    }

    public static long calculateChecksum(String json) {
        CRC32 crc32 = new CRC32();
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        crc32.update(bytes);
        return crc32.getValue();
    }
}
