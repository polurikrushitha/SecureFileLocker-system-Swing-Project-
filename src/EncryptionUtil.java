import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class EncryptionUtil {

    private static final String SECRET_KEY = "1234567890123456";

    // Encrypt Method
    public static void encryptFile(String inputFile,
                                   String outputFile) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES"
                    );

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, key);

            FileInputStream fis =
                    new FileInputStream(inputFile);

            byte[] inputBytes =
                    fis.readAllBytes();

            byte[] outputBytes =
                    cipher.doFinal(inputBytes);

            FileOutputStream fos =
                    new FileOutputStream(outputFile);

            fos.write(outputBytes);

            fis.close();
            fos.close();

            System.out.println(
                    "File Encrypted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Decrypt Method
    public static void decryptFile(String inputFile,
                                   String outputFile) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES"
                    );

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, key);

            FileInputStream fis =
                    new FileInputStream(inputFile);

            byte[] inputBytes =
                    fis.readAllBytes();

            byte[] outputBytes =
                    cipher.doFinal(inputBytes);

            FileOutputStream fos =
                    new FileOutputStream(outputFile);

            fos.write(outputBytes);

            fis.close();
            fos.close();

            System.out.println(
                    "File Decrypted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}