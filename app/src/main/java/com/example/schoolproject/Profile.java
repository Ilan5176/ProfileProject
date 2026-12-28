package com.example.schoolproject;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class Profile extends AppCompatActivity {

    private final int[] avatarDrawables = {
            R.drawable.ic_dog,
            R.drawable.ic_cat,
            android.R.drawable.sym_def_app_icon,
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_myplaces
    };
    private int currentAvatarIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        LinearLayout previewRoot = findViewById(R.id.previewRoot);
        LinearLayout cardContainer = findViewById(R.id.cardContainer);
        ImageView ivAvatar = findViewById(R.id.ivPreviewAvatar);
        ImageButton btnPreviewPrev = findViewById(R.id.btnPreviewPrev);
        ImageButton btnPreviewNext = findViewById(R.id.btnPreviewNext);
        TextView tvName = findViewById(R.id.tvPreviewName);
        TextView tvStatus = findViewById(R.id.tvPreviewStatus);
        SwitchCompat swActive = findViewById(R.id.swActive);
        LinearLayout editBar = findViewById(R.id.editBar);
        ImageButton btnEditBack = findViewById(R.id.btnEditBack);
        TextView tvEdit = findViewById(R.id.tvEdit);

        int imageRes = getIntent().getIntExtra(
                MainActivity.EXTRA_IMAGE_RES,
                android.R.drawable.sym_def_app_icon
        );
        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String date = getIntent().getStringExtra(MainActivity.EXTRA_DATE);
        String theme = getIntent().getStringExtra(MainActivity.EXTRA_THEME);
        boolean isDarkMode = getIntent().getBooleanExtra(MainActivity.EXTRA_DARK_MODE, false);

        if (name == null) name = "Name";
        if (date == null) date = "";
        if (theme == null) theme = "Classic";

        for (int i = 0; i < avatarDrawables.length; i++) {
            if (avatarDrawables[i] == imageRes) {
                currentAvatarIndex = i;
                break;
            }
        }

        ivAvatar.setImageResource(avatarDrawables[currentAvatarIndex]);

        btnPreviewPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentAvatarIndex = (currentAvatarIndex - 1 + avatarDrawables.length) % avatarDrawables.length;
                ivAvatar.setImageResource(avatarDrawables[currentAvatarIndex]);
            }
        });

        btnPreviewNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentAvatarIndex = (currentAvatarIndex + 1) % avatarDrawables.length;
                ivAvatar.setImageResource(avatarDrawables[currentAvatarIndex]);
            }
        });
        tvName.setText(name);
        tvStatus.setText("STATUS • " + theme + " • " + date);

        swActive.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                swActive.setText(isChecked ? "ACTIVE" : "INACTIVE");
            }
        });

        applyThemeAndDarkMode(previewRoot, cardContainer, tvName, tvStatus, swActive, tvEdit, theme, isDarkMode);

        View.OnClickListener goBack = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        };
        editBar.setOnClickListener(goBack);
        btnEditBack.setOnClickListener(goBack);
    }

    private void applyThemeAndDarkMode(
            LinearLayout root,
            LinearLayout card,
            TextView tvName,
            TextView tvStatus,
            SwitchCompat swActive,
            TextView tvEdit,
            String theme,
            boolean isDarkMode
    ) {
        int bgColor = isDarkMode ? Color.parseColor("#1C1B1F") : Color.parseColor("#F5F5F5");
        int cardColor;

        if (isDarkMode && "Colorful".equals(theme)) {
            cardColor = Color.parseColor("#3B234A");
        } else if (isDarkMode && "Modern".equals(theme)) {
            cardColor = Color.parseColor("#263238");
        } else if (isDarkMode) {
            cardColor = Color.parseColor("#2C2C2E");
        } else if ("Colorful".equals(theme)) {
            cardColor = Color.parseColor("#FFE0B2");
        } else if ("Modern".equals(theme)) {
            cardColor = Color.parseColor("#CFD8DC");
        } else {
            cardColor = Color.WHITE;
        }

        int textColor = isDarkMode ? Color.WHITE : Color.parseColor("#111111");

        root.setBackgroundColor(bgColor);
        card.setBackgroundColor(cardColor);
        tvName.setTextColor(textColor);
        tvStatus.setTextColor(textColor);
        swActive.setTextColor(textColor);
        tvEdit.setTextColor(textColor);
    }
}