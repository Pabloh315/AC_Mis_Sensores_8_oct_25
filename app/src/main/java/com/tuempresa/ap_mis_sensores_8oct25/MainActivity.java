package com.tuempresa.ap_mis_sensores_8oct25;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.SensorPrivacyManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listSensores;

    private Button btnActualizar;


    // saber para el examen
    private SensorManager gestorSensores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listSensores = findViewById(R.id.listSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        //Llamar al servicio de sensores (casteo)
        //saber para el examen
        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        //Metodo que carga la lista de dispositivos de fornma automatica
        cargarSensores();

        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cargarSensores();
                Toast.makeText(MainActivity.this,"Lista actualizada", Toast.LENGTH_SHORT).show();
            }
        });




    }

    private void cargarSensores() {
        List<Sensor> listaSensores = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        List<String> nombresSensores = new ArrayList<>();

        for (Sensor sensor : listaSensores) {
            nombresSensores.add(sensor.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                nombresSensores
        );

        listSensores.setAdapter(adapter);
    }
}