package com.example.prac1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.prac1.R;

public class MainActivity extends AppCompatActivity {

    private EditText name;
    private EditText wordone;
    private EditText wordtwo;

    private TextView txt1;

    private Button Submit1;
    private Button Submit2;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name_box);
        wordone = findViewById(R.id.word_one);
        wordtwo = findViewById(R.id.word_two);

        txt1 = findViewById(R.id.NameLabel);

        Submit1 = findViewById(R.id.nameButton);
        Submit2 = findViewById(R.id.compareButton);

        Submit2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text1 = wordone.getText().toString();
                String text2 = wordtwo.getText().toString();

                if (text1.equals(text2)) {
                    txt1.setText("Same");
                }
                else{
                    txt1.setText(" not Same");
                }

            }
        });

        Submit1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text = name.getText().toString();

                txt1.setText(text);
            }
        });
    }
}