package encryption;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class AESUtil {

    private static final String SECRET_KEY = "1234567890123456";

    public byte[] encrypt(byte[] data) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(SECRET_KEY.getBytes(), "AES");

            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, key);

            return cipher.doFinal(data);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    public byte[] decrypt(byte[] encryptedData) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(SECRET_KEY.getBytes(), "AES");

            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, key);

            return cipher.doFinal(encryptedData);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}