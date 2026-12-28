package com.example.schoolproject;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_IMAGE_RES = "extra_image_res";
    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_DATE = "extra_date";
    public static final String EXTRA_THEME = "extra_theme";
    public static final String EXTRA_DARK_MODE = "extra_dark_mode";

    private final int[] avatarDrawables = {
            R.drawable.ic_dog,
            R.drawable.ic_cat,
            android.R.drawable.sym_def_app_icon,
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_myplaces
    };
    private int currentIndex = 0;

    private final Context context = this;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton btnPrev = findViewById(R.id.btnPrevImage);
        ImageButton btnNext = findViewById(R.id.btnNextImage);
        ImageView ivAvatar = findViewById(R.id.ivAvatar);
        EditText etName = findViewById(R.id.etName);
        EditText etDate = findViewById(R.id.etDate);
        RadioGroup rgTheme = findViewById(R.id.rgTheme);
        ToggleButton tbDarkMode = findViewById(R.id.tbDarkMode);
        Button btnCreateCard = findViewById(R.id.btnCreateCard);

        ivAvatar.setImageResource(avatarDrawables[currentIndex]);

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex - 1 + avatarDrawables.length) % avatarDrawables.length;
                ivAvatar.setImageResource(avatarDrawables[currentIndex]);
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex + 1) % avatarDrawables.length;
                ivAvatar.setImageResource(avatarDrawables[currentIndex]);
            }
        });

        btnCreateCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                if (name.isEmpty()) {
                    name = "John Doe";
                }

                String date = etDate.getText().toString().trim();
                if (date.isEmpty()) {
                    date = "No Date";
                }

                String theme;
                int checkedId = rgTheme.getCheckedRadioButtonId();
                if (checkedId == R.id.rbModern) {
                    theme = "Modern";
                } else if (checkedId == R.id.rbColorful) {
                    theme = "Colorful";
                } else {
                    theme = "Classic";
                }

                boolean isDarkMode = tbDarkMode.isChecked();

                Intent intent = new Intent(context, Profile.class);
                intent.putExtra(EXTRA_IMAGE_RES, avatarDrawables[currentIndex]);
                intent.putExtra(EXTRA_NAME, name);
                intent.putExtra(EXTRA_DATE, date);
                intent.putExtra(EXTRA_THEME, theme);
                intent.putExtra(EXTRA_DARK_MODE, isDarkMode);
                startActivity(intent);
            }
        });
    }
}