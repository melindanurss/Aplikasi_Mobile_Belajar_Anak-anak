package com.melindanur.projectakhir;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize TextViews
        TextView textName = findViewById(R.id.text_name);
        TextView textNim = findViewById(R.id.text_nim);
        TextView textEmail = findViewById(R.id.text_email);
        TextView textProgram = findViewById(R.id.text_program);
        TextView textUniversity = findViewById(R.id.text_university);

        // Initialize Buttons
        Button btnBackHome = findViewById(R.id.btn_back_home);
        Button btnEmailAction = findViewById(R.id.btn_email_action);
        Button btnShareProfile = findViewById(R.id.btn_share_profile);

        // Initialize ImageView
        ImageView imageProfile = findViewById(R.id.image_profile);

        // Set profile data
        textName.setText("Melinda Nur Sahira");
        textNim.setText("NIM: 22533661");
        textEmail.setText("melinda@student.umpo.ac.id");
        textProgram.setText("Informatics Engineering");
        textUniversity.setText("Muhammadiyah Ponorogo");

        // Profile image click
        imageProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Melinda Nur Sahira - 22533661",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Back to Home button
        btnBackHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        // Email Me button
        btnEmailAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:melinda@student.umpo.ac.id"));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Hello from Learn Animals App");

                if (emailIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(Intent.createChooser(emailIntent, "Send email:"));
                } else {
                    Toast.makeText(ProfileActivity.this,
                            "No email app found",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Share Profile button
        btnShareProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String shareText = "Check out my Learn Animals App!\n\n" +
                        "Developer: Melinda Nur Sahira\n" +
                        "NIM: 22533661\n" +
                        "Program: Informatics Engineering\n" +
                        "University: Muhammadiyah Ponorogo";

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Learn Animals App");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

                startActivity(Intent.createChooser(shareIntent, "Share:"));
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}