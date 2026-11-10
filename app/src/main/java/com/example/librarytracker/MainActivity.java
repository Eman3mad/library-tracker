package com.example.librarytracker;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.librarytracker.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        // Display Books
        ArrayList<String> books = new ArrayList<>(Arrays.asList(
                "Java Programming",
                "English Technical",
                "Software Engineering",
                "Computer Organization & Architecture",
                "Design Thinking"
        ));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                books
        );

        binding.bookList.setAdapter(adapter);

        // Select Book
        binding.bookList.setOnItemClickListener((parent, view, position, id) -> {
            String selectedBook = adapter.getItem(position);

            Toast.makeText(this, "Selected: " + selectedBook,
                    Toast.LENGTH_SHORT).show();
        });

        // Add New Book
        binding.addBookBt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newBook = binding.bookNameEt.getText().toString().trim();

                if (!newBook.isEmpty()) {
                    books.add(newBook);
                    adapter.notifyDataSetChanged();
                    binding.bookNameEt.setText("");

                    Toast.makeText(MainActivity.this, "Book Added successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Please enter book name", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Search Button

        binding.btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = binding.etSearch.getText().toString().trim();
                Toast.makeText(MainActivity.this, "Searching for: "+query, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = binding.etSearch.getText().toString().trim();
                Toast.makeText(MainActivity.this, "Deleting: "+query, Toast.LENGTH_SHORT).show();
            }
        });

        // Delete Button
        binding.btnDelete.setOnClickListener(v -> {
            String query = binding.etSearch.getText().toString().trim();

            Toast.makeText(this, "Deleting: " + query,
                    Toast.LENGTH_SHORT).show();
        });

    }
}