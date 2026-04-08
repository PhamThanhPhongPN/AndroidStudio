package com.example.demolistviewcoban;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> arrayMonhoc;
    ArrayAdapter<String> adapter;
    ListView lsView;
    Button btnThem, btnCapnhat;
    EditText editText;
    int pos = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        lsView = findViewById(R.id.lsView);
        btnThem = findViewById(R.id.btnThem);
        btnCapnhat = findViewById(R.id.btnCapnhat);
        editText = findViewById(R.id.edText);

        // Tạo ArrayList
        arrayMonhoc = new ArrayList<>();
        arrayMonhoc.add("Android");
        arrayMonhoc.add("Java");
        arrayMonhoc.add("PHP");
        arrayMonhoc.add("Hadoop");
        arrayMonhoc.add("Sap");
        arrayMonhoc.add("Python");
        arrayMonhoc.add("Ajax");
        arrayMonhoc.add("C++");
        arrayMonhoc.add("Ruby");
        arrayMonhoc.add("Rails");

        // Adapter
        adapter = new ArrayAdapter<>(
                MainActivity.this,
                android.R.layout.simple_list_item_1,
                arrayMonhoc
        );

        lsView.setAdapter(adapter);

        // Thêm
        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String monhoc = editText.getText().toString().trim();
                if (!monhoc.isEmpty()) {
                    arrayMonhoc.add(monhoc);
                    adapter.notifyDataSetChanged();
                    editText.setText("");
                }
            }
        });

        // Cập nhật
        btnCapnhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String monhoc = editText.getText().toString().trim();
                if (pos != -1 && !monhoc.isEmpty()) {
                    arrayMonhoc.set(pos, monhoc);
                    adapter.notifyDataSetChanged();
                    editText.setText("");
                    pos = -1;
                }
            }
        });

        // Click item
        lsView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long l) {
                editText.setText(arrayMonhoc.get(i));
                pos = i;
            }
        });

        // Long click → Xoá
        lsView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int i, long l) {
                Toast.makeText(MainActivity.this,
                        "Đã xoá: " + arrayMonhoc.get(i),
                        Toast.LENGTH_SHORT).show();

                arrayMonhoc.remove(i);
                adapter.notifyDataSetChanged();
                return true;
            }
        });
    }
}