package cl.brayan.examen_brayan_vasquez;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class HomeScreenActivity extends AppCompatActivity {

    RecyclerView recyclerViewProductos;
    ProductoAdapter adapter;
    ArrayList<Producto> listaProductos;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_screen);

        db = FirebaseFirestore.getInstance();

        recyclerViewProductos = findViewById(R.id.recyclerViewProductos);

        listaProductos = new ArrayList<>();

        recyclerViewProductos.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new ProductoAdapter(listaProductos);
        recyclerViewProductos.setAdapter(adapter);

        cargarProductos();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void cargarProductos() {
        db.collection("productos").get().addOnSuccessListener(documentos -> {
            listaProductos.clear();

            for (QueryDocumentSnapshot documento : documentos) {
                Producto producto = documento.toObject(Producto.class);

                listaProductos.add(producto);
            }
            adapter.notifyDataSetChanged();

        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Error al cargar productos" + e.getMessage(), Toast.LENGTH_LONG).show();
        });
    }

}