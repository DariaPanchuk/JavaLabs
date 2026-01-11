import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class CaesarCipher {

    public static void main(String[] args) {
        String sourceFilePath = "5/2/text.txt";
        String encryptedFilePath = "5/2/encrypted.txt";
        String decryptedFilePath = "5/2/decrypted.txt";

        char secretKey = 'D';

        System.out.println("Encrypting file: " + sourceFilePath);
        encryptFile(sourceFilePath, encryptedFilePath, secretKey);

        System.out.println("Decrypting file: " + encryptedFilePath);
        decryptFile(encryptedFilePath, decryptedFilePath, secretKey);

        System.out.println("Decryption complete. Check file: " + decryptedFilePath);

        if (areFilesEqual(sourceFilePath, decryptedFilePath)) {
            System.out.println("-> Success! Files are identical.");
        } else {
            System.out.println("Failure! Files are different.");
        }
    }

    public static void encryptFile(String inputPath, String outputPath, char key) {
        try (
                BufferedReader sourceReader = new BufferedReader(
                        new FileReader(inputPath, StandardCharsets.UTF_8));

                CipherWriter encryptionWriter = new CipherWriter(
                        new FileWriter(outputPath, StandardCharsets.UTF_8), key)) {
            String currentLine;
            while ((currentLine = sourceReader.readLine()) != null) {
                encryptionWriter.write(currentLine);
                encryptionWriter.write('\n');
            }
            System.out.println(" -> Saved encrypted data to: " + outputPath);

        } catch (IOException exception) {
            System.err.println("Encryption Error: " + exception.getMessage());
        }
    }

    public static void decryptFile(String inputPath, String outputPath, char key) {
        try (
                CipherReader decryptionReader = new CipherReader(
                        new FileReader(inputPath, StandardCharsets.UTF_8), key);

                BufferedWriter destinationWriter = new BufferedWriter(
                        new FileWriter(outputPath, StandardCharsets.UTF_8))) {
            int characterCode;

            while ((characterCode = decryptionReader.read()) != -1) {
                destinationWriter.write(characterCode);
            }
            System.out.println(" -> Saved decrypted data to: " + outputPath);

        } catch (IOException exception) {
            System.err.println("Decryption Error: " + exception.getMessage());
        }
    }

    public static boolean areFilesEqual(String firstFilePath, String secondFilePath) {
        try (
                BufferedReader readerOne = new BufferedReader(
                        new FileReader(firstFilePath, StandardCharsets.UTF_8));
                BufferedReader readerTwo = new BufferedReader(
                        new FileReader(secondFilePath, StandardCharsets.UTF_8))) {

            String lineFromFirstFile;
            String lineFromSecondFile;

            while (true) {
                lineFromFirstFile = readerOne.readLine();
                lineFromSecondFile = readerTwo.readLine();

                boolean firstEnded = (lineFromFirstFile == null);
                boolean secondEnded = (lineFromSecondFile == null);

                if (firstEnded && !secondEnded)
                    return false;
                if (!firstEnded && secondEnded)
                    return false;
                if (firstEnded && secondEnded)
                    return true; 

                if (!lineFromFirstFile.equals(lineFromSecondFile)) {
                    return false;
                }
            }
        } catch (IOException exception) {
            System.err.println("Comparison Error: " + exception.getMessage());
            return false;
        }
    }
}