package com.example.assmt03;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView firstNumber;
    private TextView secondNumber;
    private TextView result;
    private EditText inputFirst;
    private double num1;
    private EditText inputSecond;
    private double num2;
    private EditText outputResult;
    private double numResult = 0;
    private Button btnAdd;
    private Button btnSubtract;
    private Button btnMultiply;
    private Button btnDivide;
    private TextView header;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstNumber = findViewById(R.id.firstNumber);
        secondNumber = findViewById(R.id.secondNumber);
        result = findViewById(R.id.result);
        inputFirst = findViewById(R.id.inputFirst);
        inputSecond = findViewById(R.id.inputSecond);
        outputResult = findViewById(R.id.outputResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        header = findViewById(R.id.header);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                num1 = Double.parseDouble(inputFirst.getText().toString());
                num2 = Double.parseDouble(inputSecond.getText().toString());

                numResult = num1 + num2;
                outputResult.setText(String.valueOf(numResult));
            }
        });

        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                num1 = Double.parseDouble(inputFirst.getText().toString());
                num2 = Double.parseDouble(inputSecond.getText().toString());

                numResult = num1 - num2;
                outputResult.setText(String.valueOf(numResult));
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                num1 = Double.parseDouble(inputFirst.getText().toString());
                num2 = Double.parseDouble(inputSecond.getText().toString());

                numResult = num1 * num2;
                outputResult.setText(String.valueOf(numResult));
            }
        });

        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                num1 = Double.parseDouble(inputFirst.getText().toString());
                num2 = Double.parseDouble(inputSecond.getText().toString());

                numResult = num1 / num2;
                outputResult.setText(String.valueOf(numResult));
            }
        });

    }
}