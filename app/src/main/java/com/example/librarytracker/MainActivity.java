package com.example.librarytracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.librarytracker.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
         String[] books ={"Java Programming",
                 "English Technical",
                 "Software engineering",
                 "Computer Organization & Architecture",
                 "Design Thinking"};
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,books);
        binding.bookList.setAdapter(adapter);
        binding.bookList.setOnItemClickListener((parent, view, position, id) ->
        {
            String selectedBook = adapter.getItem(position);
            Toast.makeText(this, "Selected: "+ selectedBook, Toast.LENGTH_SHORT).show();
        });

    }
}