package main;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends Frame implements ActionListener {
    TextField display;
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0, plus, minus, divide, multiply, equal, clear;

    Calculator(){
        display = new TextField("0");
        display.setBounds(50,50,400,50);

        clear = new Button("C");
        clear.setBounds(470,50,50,50);
        clear.addActionListener(this);

        btn0 = new Button("0");
        btn0.setBounds(300,440,50,50);
        btn0.addActionListener(this);

        btn1 = new Button("1");
        btn1.setBounds(100,120,50,50);
        btn1.addActionListener(this);

        btn2 = new Button("2");
        btn2.setBounds(200,120,50,50);
        btn2.addActionListener(this);

        btn3 = new Button("3");
        btn3.setBounds(300,120,50,50);
        btn3.addActionListener(this);

        btn4 = new Button("4");
        btn4.setBounds(100,200,50,50);
        btn4.addActionListener(this);

        btn5 = new Button("5");
        btn5.setBounds(200,200,50,50);
        btn5.addActionListener(this);

        btn6 = new Button("6");
        btn6.setBounds(300,200,50,50);
        btn6.addActionListener(this);

        btn7 = new Button("7");
        btn7.setBounds(100,280,50,50);
        btn7.addActionListener(this);

        btn8 = new Button("8");
        btn8.setBounds(200,280,50,50);
        btn8.addActionListener(this);

        btn9 = new Button("9");
        btn9.setBounds(300,280,50,50);
        btn9.addActionListener(this);

        plus = new Button("+");
        plus.setBounds(100,360,50,50);
        plus.addActionListener(this);

        minus = new Button("-");
        minus.setBounds(200,360,50,50);
        minus.addActionListener(this);

        multiply = new Button("*");
        multiply.setBounds(300,360,50,50);
        multiply.addActionListener(this);

        divide = new Button("/");
        divide.setBounds(100,440,50,50);
        divide.addActionListener(this);

        equal = new Button("=");
        equal.setBounds(200,440,50,50);
        equal.addActionListener(this);


        add(display);
        add(clear);
        add(btn0);
        add(btn1);
        add(btn2);
        add(btn3);
        add(btn4);
        add(btn5);
        add(btn6);
        add(btn7);
        add(btn8);
        add(btn9);
        add(plus);
        add(minus);
        add(multiply);
        add(divide);
        add(equal);
        setSize(600,600);
        setLayout(null);
        setTitle("Calculator");
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btn0){
            String expression = display.getText();
            expression += "0";
            display.setText(expression);
        }

        if(e.getSource() == btn1){
            String expression = display.getText();
            expression += "1";
            display.setText(expression);
        }

        if(e.getSource() == btn2){
            String expression = display.getText();
            expression += "2";
            display.setText(expression);
        }

        if(e.getSource() == btn3){
            String expression = display.getText();
            expression += "3";
            display.setText(expression);
        }

        if(e.getSource() == btn4){
            String expression = display.getText();
            expression += "4";
            display.setText(expression);
        }

        if(e.getSource() == btn5){
            String expression = display.getText();
            expression += "5";
            display.setText(expression);
        }

        if(e.getSource() == btn6){
            String expression = display.getText();
            expression += "6";
            display.setText(expression);
        }

        if(e.getSource() == btn7){
            String expression = display.getText();
            expression += "7";
            display.setText(expression);
        }

        if(e.getSource() == btn8){
            String expression = display.getText();
            expression += "8";
            display.setText(expression);
        }

        if(e.getSource() == btn9){
            String expression = display.getText();
            expression += "9";
            display.setText(expression);
        }

        if(e.getSource() == clear){
            display.setText("0");
        }

        if(e.getSource() == plus){
            String expression = display.getText();
            expression += "+";
            display.setText(expression);
        }

        if(e.getSource() == minus){
            String expression = display.getText();
            expression += "-";
            display.setText(expression);
        }

        if(e.getSource() == multiply){
            String expression = display.getText();
            expression += "*";
            display.setText(expression);
        }

        if(e.getSource() == divide){
            String expression = display.getText();
            expression += "/";
            display.setText(expression);
        }

        if (e.getSource() == equal){
            int num1, num2,i;
            char operator='0';

            String expression = display.getText();
            String tempA ="", tempB="";

            for (i=0; i< expression.length(); i++){
                if(Character.isDigit(expression.charAt(i))){
                    tempA += expression.charAt(i);
                }
                else{
                    operator = expression.charAt(i);
                    break;
                }
            }
            tempB = expression.substring(i+1);

            num1 = Integer.parseInt(tempA);
            num2 = Integer.parseInt(tempB);

            int result = 0;

            switch (operator){
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    result = num1 / num2;
                    break;
            }

            display.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
