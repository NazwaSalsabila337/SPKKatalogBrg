package com.example.katalogbarang23441066;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi daftar produk
        productList = new ArrayList<>();
        productList.add(new Product("Produk 1", "SAMSUNG S22 ULTRA",
                R.drawable.product1));
        productList.add(new Product("Produk 2", "XIAMOI FULL SCREEN",
                R.drawable.product2));
        productList.add(new Product("Produk 3", "OPPO A95",
                R.drawable.product3));
        // Tambahkan produk lain sesuai kebutuhan
        productAdapter = new ProductAdapter(productList, this);
        recyclerView.setAdapter(productAdapter);
    }
}