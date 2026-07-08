package ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;

import encryption.AESUtil;
import filehandling.ImageHandler;

public class ImageEncryptionGUI extends JFrame {

    private JButton selectButton;
    private JButton encryptButton;
    private JButton decryptButton;
    private JButton viewRecoveredButton;
    private JButton exitButton;

    private JLabel statusLabel;
    private JLabel imageLabel;

    private String selectedImagePath;

    private boolean isEncrypted = false;
    private boolean isDecrypted = false;

    public ImageEncryptionGUI() {

        setTitle("Image Encryption System");

        setSize(700, 550);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BoxLayout(getContentPane(),
                BoxLayout.Y_AXIS));

        // IMAGE PREVIEW

        imageLabel = new JLabel();

        imageLabel.setPreferredSize(
                new Dimension(500, 280));

        imageLabel.setBorder(
                BorderFactory.createTitledBorder(
                        "Image Preview"));

        JPanel imagePanel = new JPanel();

        imagePanel.add(imageLabel);

        // BUTTONS

        selectButton = new JButton("Select Image");

        encryptButton = new JButton("Encrypt Image");

        decryptButton = new JButton("Decrypt Image");

        viewRecoveredButton =
                new JButton("View Recovered");

        exitButton = new JButton("Exit");
        

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(selectButton);

        buttonPanel.add(encryptButton);

        buttonPanel.add(decryptButton);

        buttonPanel.add(viewRecoveredButton);

        buttonPanel.add(exitButton);

        // STATUS LABEL

        statusLabel = new JLabel(
                "STATUS : READY",
                SwingConstants.CENTER);

        statusLabel.setFont(
                new Font("Arial",
                        Font.BOLD,
                        18));

        statusLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT);


        add(Box.createVerticalStrut(15));

        add(imagePanel);

        add(Box.createVerticalStrut(15));

        add(buttonPanel);

        add(Box.createVerticalStrut(15));

        add(statusLabel);

        // SELECT IMAGE

        selectButton.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(null);

            if (result ==
                    JFileChooser.APPROVE_OPTION) {

                File file =
                        chooser.getSelectedFile();

                selectedImagePath =
                        file.getAbsolutePath();

                // Reset workflow
                isEncrypted = false;
                isDecrypted = false;

                ImageIcon icon =
                        new ImageIcon(selectedImagePath);

                Image scaledImage =
                        icon.getImage()
                                .getScaledInstance(
                                        500,
                                        280,
                                        Image.SCALE_SMOOTH);

                imageLabel.setIcon(
                        new ImageIcon(
                                scaledImage));

                statusLabel.setText(
                        "STATUS : IMAGE SELECTED");
            }
        });



        // ENCRYPT

        encryptButton.addActionListener(e -> {

            if (selectedImagePath == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Select Image First");

                return;
            }

            ImageHandler imageHandler =
                    new ImageHandler();

            AESUtil aes =
                    new AESUtil();

            byte[] imageData =
                    imageHandler.readImage(
                            selectedImagePath);

            byte[] encryptedData =
                    aes.encrypt(imageData);

            imageHandler.saveEncryptedFile(
                    encryptedData);

            isEncrypted = true;
            isDecrypted = false;

            statusLabel.setText(
                    "STATUS : ENCRYPTION SUCCESSFUL");

            JOptionPane.showMessageDialog(
                    null,
                    "Image Encrypted Successfully");
        });


        // DECRYPT

        decryptButton.addActionListener(e -> {

            if (!isEncrypted) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Encrypt Image First");

                return;
            }

            ImageHandler imageHandler =
                    new ImageHandler();

            AESUtil aes =
                    new AESUtil();

            byte[] encryptedData =
                    imageHandler.readEncryptedFile();

            byte[] decryptedData =
                    aes.decrypt(encryptedData);

            imageHandler.saveDecryptedImage(
                    decryptedData);

            isDecrypted = true;

            statusLabel.setText(
                    "STATUS : DECRYPTION SUCCESSFUL");

            JOptionPane.showMessageDialog(
                    null,
                    "Image Decrypted Successfully");
        });


        // VIEW RECOVERED IMAGE

        viewRecoveredButton.addActionListener(e -> {

            if (!isDecrypted) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Decrypt Image First");

                return;
            }

            JFrame frame =
                    new JFrame("Recovered Image");

            frame.setSize(700, 500);

            frame.setLocationRelativeTo(null);

            JLabel recoveredLabel =
                    new JLabel();

            ImageIcon icon =
                    new ImageIcon(
                            "resources/images/recovered.png");

            Image scaled =
                    icon.getImage()
                            .getScaledInstance(
                                    650,
                                    400,
                                    Image.SCALE_SMOOTH);

            recoveredLabel.setIcon(
                    new ImageIcon(scaled));

            frame.add(
                    new JScrollPane(
                            recoveredLabel));

            frame.setVisible(true);
        });

        // EXIT

        exitButton.addActionListener(e -> {

            System.exit(0);
        });



        setVisible(true);
    }
}