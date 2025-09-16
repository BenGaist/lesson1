package com.example.lesson1;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.List;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final double  shekToEuro = 3.9;
        final double shekTodollar = 3.5;
        final double dollarToShek = 0.3;
        final double euroToShek = 0.26;



        Button convertButton = findViewById(R.id.ConvertButton);
        Button fromButton = findViewById(R.id.fromButton);
        Button whereButton = findViewById(R.id.whereButton);
        EditText edit = findViewById(R.id.editText);
        TextView text = findViewById(R.id.textView);


        fromButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final String[] currencies = {"ILS", "USD", "EUR"};

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Choose FROM currency")
                        .setItems(currencies, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                                String chosen = currencies[which];
                                fromButton.setText(chosen);
                            }
                        });
                builder.create().show();

            }
        });
        whereButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String[] currencies = {"ILS", "USD", "EUR"};

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Choose TO currency")
                        .setItems(currencies, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                String chosen = currencies[which];
                                whereButton.setText(chosen);
                            }
                        });
                builder.create().show();
            }
        });

        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String inputStr = edit.getText().toString();

                if (inputStr.isEmpty()) {
                    text.setText("Enter an amount first!");
                    return;
                }

                double amount = Double.parseDouble(inputStr);

                String fromCurrency = fromButton.getText().toString();
                String toCurrency = whereButton.getText().toString();

                double result = amount;

                // Step 1: Convert to ILS
                if (fromCurrency.equals("USD")) {
                    result = amount / dollarToShek;
                } else if (fromCurrency.equals("EUR")) {
                    result = amount / euroToShek;
                }

                // Step 2: Convert from ILS to target
                if (toCurrency.equals("USD")) {
                    result = result * dollarToShek;
                } else if (toCurrency.equals("EUR")) {
                    result = result * euroToShek;
                }

                text.setText(amount + " " + fromCurrency + " = " + result + " " + toCurrency);

                // Save to database
                AppDatabase db = AppDatabase.getInstance(MainActivity.this);
                Conversion conversion = new Conversion(amount, fromCurrency, toCurrency, result);
                db.conversionDao().insert(conversion);

                List<Conversion> all = db.conversionDao().getAll();
                Conversion last = all.get(all.size() - 1);

                Toast.makeText(
                        MainActivity.this,
                        "Saved! Total: " + all.size() +
                                "\nLast: " + last.amount + " " + last.fromCurrency +
                                " → " + last.result + " " + last.toCurrency,
                        Toast.LENGTH_LONG
                ).show();
            }
        });








    }




}