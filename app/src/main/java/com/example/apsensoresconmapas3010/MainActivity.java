package com.example.apsensoresconmapas3010;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity implements AccelerometerFragment.OnMovementListener {

    private MapFragment mapFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mapFragment = (MapFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_map);
    }

    @Override
    public void onMovementDetected(boolean isMoving) {
        if (mapFragment != null) {
            mapFragment.updateMarkerMovement(isMoving);
        }
    }
}
