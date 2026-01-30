package com.example.lab_2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    // Declare variables for referencing later
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    // Tracking variable for deletion
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Find the references to the UI components
        cityList = findViewById(R.id.city_list);
        Button addCityButton = findViewById(R.id.add_city_button);
        Button deleteCityButton = findViewById(R.id.delete_city_button);
        EditText addCityEditText = findViewById(R.id.add_city_edit_text);

        // 2. Define the initial data (City names)
        String[] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        // 3. Initialize ArrayList and add data [cite: 271, 273]
        dataList = new ArrayList<>(Arrays.asList(cities));

        // 4. Link content.xml to the dataList using ArrayAdapter [cite: 274, 317]
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);

        // 5. Connect the ListView to the ArrayAdapter [cite: 276, 318]
        cityList.setAdapter(cityAdapter);

        // --- Lab 2 Participation Functionality ---

        // Logic to ADD a city
        addCityButton.setOnClickListener(v -> {
            String cityName = addCityEditText.getText().toString();
            if (!cityName.isEmpty()) {
                dataList.add(cityName); // Add new city to data source
                cityAdapter.notifyDataSetChanged(); // Refresh the list view
                addCityEditText.setText(""); // Clear input field
            }
        });

        // Logic to SELECT a city for deletion
        cityList.setOnItemClickListener((adapterView, view, position, id) -> {
            selectedPosition = position; // Save the index of the clicked city
        });

        // Logic to SELECT a city for deletion
        cityList.setOnItemClickListener((adapterView, view, position, id) -> {
            selectedPosition = position; // Save the index

            // ADD THIS LINE: Shows a popup with the name of the selected city
            String selectedCity = dataList.get(position);
            android.widget.Toast.makeText(MainActivity.this, "Selected: " + selectedCity, android.widget.Toast.LENGTH_SHORT).show();
        });

        addCityButton.setOnClickListener(v -> {
            String cityName = addCityEditText.getText().toString().trim();
            if (!cityName.isEmpty()) {
                dataList.add(cityName); // 1. Add to the ArrayList source [cite: 273, 316]
                cityAdapter.notifyDataSetChanged(); // 2. CRITICAL: Tells the ListView to refresh the UI [cite: 276]
                addCityEditText.setText(""); // 3. Clear the input [cite: 276]

                // Optional: Scroll to the bottom so you can see the new city immediately
                cityList.setSelection(cityAdapter.getCount() - 1);
            }
        });

        // Logic to DELETE the selected city
        deleteCityButton.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                dataList.remove(selectedPosition); // Remove from data source
                cityAdapter.notifyDataSetChanged(); // Refresh the list view
                selectedPosition = -1; // Reset selection to avoid accidental deletions
            }
        });
    }
}