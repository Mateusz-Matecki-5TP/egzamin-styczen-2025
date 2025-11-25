package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    List<Photo> photos = new ArrayList<>(List.of(
        new Photo("obraz1", 1, 22),
        new Photo("obraz2", 1, 321),
        new Photo("obraz3", 2, 12),
        new Photo("obraz4", 2, 43),
        new Photo("obraz5", 2, 11),
        new Photo("obraz6", 3, 33),
        new Photo("obraz7", 2, 22),
        new Photo("obraz8", 1, 2),
        new Photo("obraz9", 2, 123),
        new Photo("obraz10", 2, 35),
        new Photo("obraz11", 2, 43),
        new Photo("obraz12", 3, 53)
    ));

    public LinearLayout container;
    public LayoutInflater inflater;

    public Switch switch1;
    public Switch switch2;
    public Switch switch3;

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

        container = findViewById(R.id.container);
        inflater = LayoutInflater.from(this);

        switch1 = findViewById(R.id.switch1);
        switch2 = findViewById(R.id.switch2);
        switch3 = findViewById(R.id.switch3);

        render();

        View.OnClickListener filterListener = v -> render();
        switch1.setOnClickListener(filterListener);
        switch2.setOnClickListener(filterListener);
        switch3.setOnClickListener(filterListener);
    }

    public void render() {
        container.removeAllViews();

        for (Photo item : photos) {
            boolean show = false;

            if (item.getCategory() == 1 && switch1.isChecked()) {
                show = true;
            }

            if (item.getCategory() == 2 && switch2.isChecked()) {
                show = true;
            }

            if (item.getCategory() == 3 && switch3.isChecked()) {
                show = true;
            }

            if (!show) continue;

            View view = inflater.inflate(R.layout.gallery_item, container, false);

            ImageView imageView = view.findViewById(R.id.imageView);
            TextView textDownloads = view.findViewById(R.id.textDownloads);
            Button buttonDownload = view.findViewById(R.id.buttonDownload);

            textDownloads.setText("Pobrań: " + item.getDownloads());

            int imageResId = getResources().getIdentifier(item.getFilename(), "drawable", getPackageName());
            if (imageResId != 0) imageView.setImageResource(imageResId);

            buttonDownload.setOnClickListener(v -> {
                item.download();
                textDownloads.setText("Pobrań: " + item.getDownloads());
            });

            container.addView(view);
        }
    }
}