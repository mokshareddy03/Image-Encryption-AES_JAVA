package filehandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ImageHandler {

    public byte[] readImage(String imagePath) {

        try {

            File file = new File(imagePath);

            FileInputStream fis = new FileInputStream(file);

            byte[] imageBytes = new byte[(int) file.length()];

            fis.read(imageBytes);

            fis.close();

            return imageBytes;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public void saveEncryptedFile(byte[] encryptedData) {

        try {

            FileOutputStream fos =
                    new FileOutputStream("resources/images/encrypted.dat");

            fos.write(encryptedData);

            fos.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public byte[] readEncryptedFile() {

        try {

            File file =
                    new File("resources/images/encrypted.dat");

            FileInputStream fis =
                    new FileInputStream(file);

            byte[] data =
                    new byte[(int) file.length()];

            fis.read(data);

            fis.close();

            return data;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public void saveDecryptedImage(byte[] imageData) {

        try {

            FileOutputStream fos =
                    new FileOutputStream(
                            "resources/images/recovered.png");

            fos.write(imageData);

            fos.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}