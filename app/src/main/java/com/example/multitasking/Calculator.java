package com.example.multitasking;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Calculator extends AppCompatActivity {

    TextView input1, input2, result;
    String currentInput = "";
    String value1 = "", value2 = "";
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        input1 = findViewById(R.id.input1);
        input2 = findViewById(R.id.input2);
        result = findViewById(R.id.result);

        int[] numberBtnIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            currentInput += b.getText().toString();
            if (operator.isEmpty()) {
                value1 = currentInput;
                input1.setText(value1);
            } else {
                value2 = currentInput;
                input2.setText(value2);
            }
        };

        for (int id : numberBtnIds) {
            findViewById(id).setOnClickListener(numberListener);
        }

        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());

        findViewById(R.id.backButton).setOnClickListener(v -> {
            Intent intent = new Intent(Calculator.this, Allfunctionpage.class);
            startActivity(intent);
            finish();
        });
    }

    void setOperator(String op) {
        if (!value1.isEmpty()) {
            operator = op;
            currentInput = "";
        }
    }

    void calculate() {
        if (value1.isEmpty() || value2.isEmpty() || operator.isEmpty()) return;

        double v1 = Double.parseDouble(value1);
        double v2 = Double.parseDouble(value2);
        double res = 0;

        switch (operator) {
            case "+": res = v1 + v2; break;
            case "-": res = v1 - v2; break;
            case "*": res = v1 * v2; break;
            case "/": res = v2 != 0 ? v1 / v2 : 0; break;
        }

        result.setText("Result: " + res);
    }

    void clearAll() {
        value1 = "";
        value2 = "";
        operator = "";
        currentInput = "";
        input1.setText("");
        input2.setText("");
        result.setText("Result");
    }
}
