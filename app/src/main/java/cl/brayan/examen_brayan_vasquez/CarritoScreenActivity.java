package cl.brayan.examen_brayan_vasquez;

import android.content.Intent;
import android.icu.text.UnicodeSetSpanner;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CarritoScreenActivity extends AppCompatActivity {

    RecyclerView recyclerViewCarrito;

    TextView txtTotal;

    Button btnSiguiente;

    ArrayList<ItemCarrito> carrito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_carrito_screen);

        recyclerViewCarrito = findViewById(R.id.recyclerViewCarrito);
        txtTotal = findViewById(R.id.txtTotal);
        btnSiguiente = findViewById(R.id.btnSiguiente);

        carrito = (ArrayList<ItemCarrito>) getIntent().getSerializableExtra("carrito");

        if(carrito == null) {
            carrito = new ArrayList<>();
        }

        recyclerViewCarrito.setLayoutManager(new LinearLayoutManager(this));

        CarritoAdapter adapter = new CarritoAdapter(carrito, txtTotal);
        recyclerViewCarrito.setAdapter(adapter);

        btnSiguiente.setOnClickListener(v -> {
            Intent intent = new Intent(CarritoScreenActivity.this, MapsScreenActivity.class);
            startActivity(intent);

            Toast.makeText(this, "Seleccionar sucursal", Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}