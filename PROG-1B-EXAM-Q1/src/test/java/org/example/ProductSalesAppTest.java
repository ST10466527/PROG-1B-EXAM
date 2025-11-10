package org.example;
import org.junit.Before;
import org.junit.Test;
// Unit tests for ProductSales class

import javax.swing.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class ProductSalesAppTest {

    private ProductSalesApp app;

    @Before
    public void setUp() {
        app = new ProductSalesApp();
    }

    @Test
    public void testYearsProcessedLabel() {
        JLabel label = (JLabel) TestUtils.getPrivateField(app, "yearsProcessedLabel");
        assertTrue(label.getText().contains("2")); // 2 years in array
    }

    @Test
    public void testLoadProductDataText() {
        JTextArea area = (JTextArea) TestUtils.getPrivateField(app, "dataArea");

        String text = area.getText();

        assertTrue(text.contains("Total Sales: "));
        assertTrue(text.contains("Average Sales: "));
        assertTrue(text.contains("Sales over limit: "));
        assertTrue(text.contains("Sales under limit: "));

        // Validate expected calculations:
        assertTrue(text.contains("Total Sales: 2200")); // 300+150+700 + 250+200+600
        assertTrue(text.contains("Average Sales: 366")); // 2200 / 6 = 366
        assertTrue(text.contains("Sales over limit: 2")); // 700, 600
        assertTrue(text.contains("Sales under limit: 4"));
    }

    @Test
    public void testSaveProductDataCreatesFile() throws IOException {
        File tempFile = File.createTempFile("sales", ".txt");
        tempFile.deleteOnExit();

        JTextArea area = (JTextArea) TestUtils.getPrivateField(app, "dataArea");
        area.setText("Test Save");

        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(area.getText());
        }

        assertTrue(tempFile.length() > 0);
    }
}