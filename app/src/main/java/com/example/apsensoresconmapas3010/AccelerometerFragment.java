package com.example.apsensoresconmapas3010;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class AccelerometerFragment extends Fragment implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private TextView xValue, yValue, zValue;
    private OnMovementListener movementListener;
    private static final float MOVEMENT_THRESHOLD = 1.5f;

    public interface OnMovementListener {
        void onMovementDetected(boolean isMoving);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnMovementListener) {
            movementListener = (OnMovementListener) context;
        } else {
            throw new RuntimeException(context.toString() + " debe implementar OnMovementListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_accelerometer, container, false);
        xValue = view.findViewById(R.id.x_value);
        yValue = view.findViewById(R.id.y_value);
        zValue = view.findViewById(R.id.z_value);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        sensorManager = (SensorManager) getActivity().getSystemService(Context.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        xValue.setText("X: " + String.format("%.2f", x));
        yValue.setText("Y: " + String.format("%.2f", y));
        zValue.setText("Z: " + String.format("%.2f", z));

        double magnitude = Math.sqrt(x * x + y * y + z * z);
        boolean isMoving = magnitude > MOVEMENT_THRESHOLD;
        movementListener.onMovementDetected(isMoving);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
