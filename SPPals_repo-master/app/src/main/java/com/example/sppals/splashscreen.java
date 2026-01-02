package com.example.sppals;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


public class splashscreen extends AppCompatActivity {
    LottieAnimationView lottie;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splashscreen);

        lottie = findViewById(R.id.lottie);
        lottie.animate().translationZBy(2000).setDuration(900000).setStartDelay(10);

        // Initialize and start the media player
        mediaPlayer = MediaPlayer.create(this, R.raw.splashsong);
        mediaPlayer.start();


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                // Optionally stop the music when transitioning to the main activity
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    mediaPlayer.release();
                    mediaPlayer = null;
                }
                checkUser();
            }
        }, 5000);
    }


    public void checkUser() {


        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if(user != null) {
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
            startActivity(intent);
            finish();
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Release the media player if the activity is destroyed
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}