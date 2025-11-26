package com.example.qrapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {
    ImageView qrImage;
    TextView qrText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        qrImage = findViewById(R.id.qrImage);
        qrText = findViewById(R.id.qrText);

        String qrContent = getIntent().getStringExtra("qr_text");

        qrText.setText(qrContent);

        if (qrContent.equalsIgnoreCase("Дом")) {
            qrImage.setImageResource(R.drawable.house);
        }
        else if (qrContent.equalsIgnoreCase("Машина")) {
            qrImage.setImageResource(R.drawable.car);
        }
        else if (qrContent.equalsIgnoreCase("Дерево")) {
            qrImage.setImageResource(R.drawable.tree);
        }
        else {
            qrImage.setImageResource(R.drawable.default_image);
        }
    }
}