package com.rushikesh111.bmiCalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        Button calculateButton = findViewById(R.id.btn_calculate);
        EditText weightEditText = findViewById(R.id.edt_weight);
        EditText heightEditText = findViewById(R.id.edt_height);
        TextView resultTextView = findViewById(R.id.result);

       calculateButton.setOnClickListener(new View.OnClickListener(){

           @Override
           public void onClick(View v) {
              double height=Double.parseDouble(heightEditText.getText().toString());
              double weight=Double.parseDouble(weightEditText.getText().toString());
              double bmi=weight/(height*height);
              resultTextView.setText("you are healthy");
           }
       });



    }
}