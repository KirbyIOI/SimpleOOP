package com.health.simpleoop;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "PetLifecycleApp";

    // OOP Polymorphic reference: Can safely point to a Dog object OR a Cat object
    private Pet myPet;
    private TextView statusTextView;
    private int savedEnergy = 100; // Temporary storage for lifecycle pause/resume transitions

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate: Activity memory initialized.");

        statusTextView = findViewById(R.id.statusTextView);
        Spinner petSpinner = findViewById(R.id.petSpinner);
        Button btnSound = findViewById(R.id.btnSound);
        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnSleep = findViewById(R.id.btnSleep);

        // Populate Spinner choices
        String[] options = {"Dog (Buddy)", "Cat (Whiskers)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, options);
        petSpinner.setAdapter(adapter);

        // Switch objects dynamically based on dropdown choice
        petSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    myPet = new Dog("Buddy");
                } else {
                    myPet = new Cat("Whiskers");
                }
                myPet.energy = savedEnergy; // Retain current tracked energy across swaps
                statusTextView.setText(myPet.getName() + " is ready! Current energy: " + myPet.energy + "%");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Button Interactivity
        btnSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                statusTextView.setText(myPet.makeSound());
            }
        });

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                statusTextView.setText(myPet.play());
                savedEnergy = myPet.energy;
            }
        });

        btnSleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myPet.sleep();
                savedEnergy = myPet.energy;
                statusTextView.setText(myPet.getName() + " is fully rested!");
            }
        });
    }

    // --- Lifecycle Methods ---
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: UI active. Restoring current energy state.");
        if (myPet != null) {
            myPet.energy = savedEnergy;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: App losing user focus. Stashing current energy.");
        if (myPet != null) {
            savedEnergy = myPet.energy;
        }
    }
}