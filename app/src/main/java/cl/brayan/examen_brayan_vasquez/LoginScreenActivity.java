package cl.brayan.examen_brayan_vasquez;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class LoginScreenActivity extends AppCompatActivity {

    EditText edtCorreo, edtContrasena;

    Button btnIniciarSesion, btnCrearCuenta;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_screen);

        edtCorreo = findViewById(R.id.edtCorreo);
        edtContrasena = findViewById(R.id.edtContrasena);

        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);

        auth = FirebaseAuth.getInstance();

        btnIniciarSesion.setOnClickListener(v -> {
            String correo = edtCorreo.getText().toString().trim();
            String contrasena = edtContrasena.getText().toString();

            if(correo.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            if(contrasena.length() < 6) {
                Toast.makeText(this, "Contraseña demasiado corta, minimo 6 caracteres", Toast.LENGTH_SHORT).show();
            }
            else {
                auth.signInWithEmailAndPassword(correo, contrasena).addOnCompleteListener(this, task -> {
                    if(task.isSuccessful()) {
                        Toast.makeText(this, "Iniciando sesion...", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginScreenActivity.this, HomeScreenActivity.class);

                        intent.setFlags(intent.FLAG_ACTIVITY_NEW_TASK | intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    }
                    else {
                        Toast.makeText(this, "Error al iniciar sesion.", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        btnCrearCuenta.setOnClickListener(v -> {
            Intent intent = new Intent(LoginScreenActivity.this, RegisterScreenActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}