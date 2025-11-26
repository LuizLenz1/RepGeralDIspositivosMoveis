package com.example.sensortest;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    SensorManager mSensorManager;
    Sensor mSensorLight;
    Sensor mSensorPressure;
    TextView mTvSensorPressure;
    TextView mTvSensorLight;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        mTvSensorLight = findViewById(R.id.Tv_SensorLight);
        mTvSensorPressure = findViewById(R.id.Tv_SensorPressure);

        mSensorManager = (SensorManager) getSystemService(getApplicationContext().SENSOR_SERVICE);

        mSensorLight = mSensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        mSensorPressure = mSensorManager.getDefaultSensor(Sensor.TYPE_PRESSURE);

        mSensorManager.registerListener(this, mSensorLight, SensorManager.SENSOR_DELAY_NORMAL);
        mSensorManager.registerListener(this, mSensorPressure, SensorManager.SENSOR_DELAY_NORMAL);

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {


    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        int SensorType = event.sensor.getType();
        // descobre o tipo do sensor, recomendado para quando tem mais de um sensor em uso.

        if(SensorType == 6){
            float currentValues = event.values[0];
            mTvSensorPressure.setText(Float.toString(currentValues));

        }else if(SensorType == 5){
            float currentValues = event.values[0];
            mTvSensorLight.setText(Float.toString(currentValues));

        }

    }


}