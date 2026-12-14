package com.example.prac3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.prac3.R;

public class MainActivity extends AppCompatActivity {

    private EditText NumOne;
    private TextView res;

    private Button zero, one, two, three, four;
    private Button five, six, seven, eight, nine;
    private Button add, sub, mul, div, Equal, clear;

    double a, b, result;
    String op = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        NumOne = findViewById(R.id.NumOne);
        res = findViewById(R.id.Result);

        zero = findViewById(R.id.zerobutton);
        one = findViewById(R.id.onebutton);
        two = findViewById(R.id.twobutton);
        three = findViewById(R.id.threebutton);
        four = findViewById(R.id.fourbutton);
        five = findViewById(R.id.fivebutton);
        six = findViewById(R.id.sixbutton);
        seven = findViewById(R.id.sevenbutton);
        eight = findViewById(R.id.eightbutton);
        nine = findViewById(R.id.ninebutton);

        add = findViewById(R.id.addbutton);
        sub = findViewById(R.id.subbutton);
        mul = findViewById(R.id.mulbutton);
        div = findViewById(R.id.divbutton);
        Equal = findViewById(R.id.Equalbutton);
        clear = findViewById(R.id.Cbutton);

        // NUMBER 0
        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "0");
            }
        });

        // NUMBER 1
        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "1");
            }
        });

        // NUMBER 2
        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "2");
            }
        });

        // NUMBER 3
        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "3");
            }
        });

        // NUMBER 4
        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "4");
            }
        });

        // NUMBER 5
        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "5");
            }
        });

        // NUMBER 6
        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "6");
            }
        });

        // NUMBER 7
        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "7");
            }
        });

        // NUMBER 8
        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "8");
            }
        });

        // NUMBER 9
        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NumOne.setText(NumOne.getText().toString() + "9");
            }
        });

        // ADDITION
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NumOne.getText().toString().isEmpty()) return;

                a = Double.parseDouble(NumOne.getText().toString());
                op = "+";
                NumOne.setText("");
                res.setText("");
            }
        });

        // SUBTRACTION
        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NumOne.getText().toString().isEmpty()) return;

                a = Double.parseDouble(NumOne.getText().toString());
                op = "-";
                NumOne.setText("");
                res.setText("");
            }
        });

        // MULTIPLICATION
        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NumOne.getText().toString().isEmpty()) return;

                a = Double.parseDouble(NumOne.getText().toString());
                op = "*";
                NumOne.setText("");
                res.setText("");
            }
        });

        // DIVISION
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NumOne.getText().toString().isEmpty()) return;

                a = Double.parseDouble(NumOne.getText().toString());
                op = "/";
                NumOne.setText("");
                res.setText("");
            }
        });

        // EQUAL BUTTON
        Equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NumOne.getText().toString().isEmpty() || op.isEmpty())
                    return;

                b = Double.parseDouble(NumOne.getText().toString());

                if (op.equals("+")) {
                    result = a + b;
                }
                else if (op.equals("-")) {
                    result = a - b;
                }
                else if (op.equals("*")) {
                    result = a * b;
                }
                else if (op.equals("/")) {

                    if (b == 0) {
                        res.setText("CANT DIVIDE BY 0");
                        NumOne.setText("");
                        op = "";
                        return;
                    }

                    result = a / b;
                }

                String txt = Double.toString(result);
                res.setText(txt);
                NumOne.setText("");
                op = "";
            }
        });

        // CLEAR BUTTON
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                NumOne.setText("");
                res.setText("");

                a = 0;
                b = 0;
                result = 0;
                op = "";
            }
        });

    }
}