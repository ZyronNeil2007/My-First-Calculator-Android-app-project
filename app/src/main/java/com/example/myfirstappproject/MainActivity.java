package com.example.myfirstappproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView display, formulaDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = Double.NaN;
    private DecimalFormat decimalFormat = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        formulaDisplay = findViewById(R.id.formula_display);

        int[] numberButtons = {
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9, R.id.btn_dot
        };

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();
            
            if (text.equals(".") && currentInput.contains(".")) {
                return;
            }
            
            currentInput += text;
            display.setText(currentInput);
            
            // Update formula display as user types
            if (!Double.isNaN(firstValue)) {
                formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
            }
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        findViewById(R.id.btn_add).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btn_sub).setOnClickListener(v -> setOperator("−"));
        findViewById(R.id.btn_mul).setOnClickListener(v -> setOperator("×"));
        findViewById(R.id.btn_div).setOnClickListener(v -> setOperator("÷"));

        findViewById(R.id.btn_percent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double value = Double.parseDouble(currentInput) / 100;
                currentInput = decimalFormat.format(value);
                display.setText(currentInput);
                if (!Double.isNaN(firstValue)) {
                    formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
                }
            }
        });

        findViewById(R.id.btn_clear).setOnClickListener(v -> {
            currentInput = "";
            firstValue = Double.NaN;
            operator = "";
            display.setText("0");
            formulaDisplay.setText("");
        });

        findViewById(R.id.btn_back).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                display.setText(currentInput.isEmpty() ? "0" : currentInput);
                
                if (!Double.isNaN(firstValue)) {
                    if (currentInput.isEmpty()) {
                        formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
                    } else {
                        formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
                    }
                }
            }
        });

        findViewById(R.id.btn_equal).setOnClickListener(v -> calculate());
    }

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            if (!Double.isNaN(firstValue)) {
                // Perform intermediate calculation if another operator is pressed
                intermediateCalculate();
            } else {
                firstValue = Double.parseDouble(currentInput);
            }
            operator = op;
            formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
            currentInput = "";
        } else if (!Double.isNaN(firstValue)) {
            // Change operator if one was already set but no second operand typed yet
            operator = op;
            formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
        }
    }

    private void intermediateCalculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            firstValue = performOperation(firstValue, secondValue, operator);
            display.setText(decimalFormat.format(firstValue));
        }
    }

    private void calculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = performOperation(firstValue, secondValue, operator);

            if (Double.isNaN(result)) {
                display.setText("Error");
                currentInput = "";
                firstValue = Double.NaN;
                formulaDisplay.setText("");
            } else {
                String resultStr = decimalFormat.format(result);
                formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator + " " + decimalFormat.format(secondValue) + " =");
                display.setText(resultStr);
                currentInput = resultStr;
                firstValue = Double.NaN;
                operator = "";
            }
        }
    }

    private double performOperation(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷": return b != 0 ? a / b : Double.NaN;
            default: return b;
        }
    }
}
