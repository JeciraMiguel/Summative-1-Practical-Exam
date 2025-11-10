package org.example;

import javax.swing.*;

public class ProductSalesApplication {
    public static void  main (String[] args){
        //setting up the arrays
        String[] salesPerYear = {"Sales for year 1","Sales for year 2"};
        String[] product = {"Microphone", "Speakers", "Mixing Desk"};
        double [][] sales = new double[salesPerYear.length][product.length];

        // Input for sales using jOption
        for (int i = 0; i < salesPerYear.length; i++){
            for (int j = 0; j < product.length; j++){
                String input = JOptionPane.showInputDialog(
                        null,
                        "Enter the " + salesPerYear[i] + "for " + product[j],
                      package org.example;

import javax.swing.*;

                public class ProductSalesApplication {
                    public static void main(String[] args) {
                        SwingUtilities.invokeLater(() -> new ProductSalesFrame().setVisible(true));
                    }
                }
                "Sales Input",
                        JOptionPane.QUESTION_MESSAGE);
                // in case the user cancels or exit the program
                if (input == null) {
                    JOptionPane.showMessageDialog(null,"Program cancelled");
                    System.exit(0);
                }
                // converting input to a number
                sales [i][j] = Double.parseDouble(input);
            }
        }
        SalesYear salesPerYear = new SalesYear();

    }

}
