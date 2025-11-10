package org.example;
import javax.swing.*;
import java.util.Scanner;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ProductSalesApp extends JFrame {
    private JTextArea dataArea;
    private JLabel yearsProcessedLabel;
    private int[][] salesData = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}   // Year 2
    };
    private final int salesLimit = 500;

    public ProductSalesApp() {
        setLayout(new BorderLayout());

        // creating buttons with JPanel
        JPanel buttonPanel = new JPanel();
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.NORTH);

        // creating the text area to display data
        dataArea = new JTextArea(5, 20);
        dataArea.setEditable(false);
        add(new JScrollPane(dataArea), BorderLayout.CENTER);

        // creating the label for the years processed
        yearsProcessedLabel = new JLabel("Years Processed: " + salesData.length);
        add(yearsProcessedLabel, BorderLayout.SOUTH);

        // buttons in action
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadProductData();
            }
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProductData();
            }
        });
        // final load of the product data
        loadProductData();

        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void loadProductData() {
        int totalSales = 0;
        int salesOverLimit = 0;
        int salesUnderLimit = 0;

        for (int[] yearSales : salesData) {
            for (int sales : yearSales) {
                totalSales += sales;
                if (sales > salesLimit) {
                    salesOverLimit++;
                } else {
                    salesUnderLimit++;
                }
            }
        }

        int averageSales = totalSales / (salesData.length * salesData[0].length);

        dataArea.setText(
                "Total Sales: " + totalSales + "\n" +
                        "Average Sales: " + averageSales + "\n" +
                        "Sales over limit: " + salesOverLimit + "\n" +
                        "Sales under limit: " + salesUnderLimit
        );
    }

    private void saveProductData() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(dataArea.getText());
                JOptionPane.showMessageDialog(this, "Data saved to " + file.getAbsolutePath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new ProductSalesApp();
    }
}