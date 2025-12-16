package com.mycompany.mavenproject7;

import java.awt.*;
import java.awt.event.*;

public class Calc extends Frame implements ActionListener {

    // Number buttons
    Button btn0 = new Button("0");
    Button btn1 = new Button("1");
    Button btn2 = new Button("2");
    Button btn3 = new Button("3");
    Button btn4 = new Button("4");
    Button btn5 = new Button("5");
    Button btn6 = new Button("6");
    Button btn7 = new Button("7");
    Button btn8 = new Button("8");
    Button btn9 = new Button("9");

    // Operator buttons
    Button btnAdd = new Button("+");
    Button btnSub = new Button("-");
    Button btnMul = new Button("*");
    Button btnDiv = new Button("/");
    Button btnEq = new Button("=");
    Button btnC = new Button("C");

    TextField display = new TextField();

    double num1 = 0;
    double num2 = 0;
    String operator = "";

    public Calc() {
        setLayout(null);

        // Display
        display.setBounds(50, 20, 230, 30);
        display.setEditable(false);
        add(display);

        int w = 50, h = 50, spacing = 10;
        int startX = 50, startY = 60;

        // Add number buttons
        Button[] nums = {btn7, btn8, btn9, btn4, btn5, btn6, btn1, btn2, btn3, btn0};
        int index = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 3; col++) {
                if (index >= nums.length) break;
                int x = startX + col * (w + spacing);
                int y = startY + row * (h + spacing);
                // Place 0 button in the center bottom
                if (nums[index] == btn0) {
                    x = startX + (w + spacing);
                    y = startY + 3 * (h + spacing);
                }
                nums[index].setBounds(x, y, w, h);
                add(nums[index]);
                nums[index].addActionListener(this);
                index++;
            }
        }

        // Add operator buttons vertically
        Button[] ops = {btnAdd, btnSub, btnMul, btnDiv, btnEq, btnC};
        for (int i = 0; i < ops.length; i++) {
            int x = startX + 3 * (w + spacing);
            int y = startY + i * (h + spacing);
            ops[i].setBounds(x, y, w, h);
            add(ops[i]);
            ops[i].addActionListener(this);
        }

        setSize(350, 350);
        setTitle("Calculator");
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Button source = (Button) e.getSource();
        String label = source.getLabel();

        if ("0123456789".contains(label)) {
            display.setText(display.getText() + label);
        } else if ("+-*/".contains(label)) {
            num1 = Double.parseDouble(display.getText());
            operator = label;
            display.setText("");
        } else if (label.equals("=")) {
            num2 = Double.parseDouble(display.getText());
            double result = 0;
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": result = num1 / num2; break;
            }
            display.setText("" + result);
            num1 = result;
        } else if (label.equals("C")) {
            display.setText("");
            num1 = num2 = 0;
            operator = "";
        }
    }
}
