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

public class RegisterScreenActivity extends AppCompatActivity {

    EditText edtRegistrarCorreo, edtRegistrarContrasena, edtConfirmarContrasena;

    Button btnRegistrarCuenta;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_screen);

        edtRegistrarCorreo = findViewById(R.id.edtRegistrarCorreo);
        edtRegistrarContrasena = findViewById(R.id.edtRegistrarContrasena);
        edtConfirmarContrasena = findViewById(R.id.edtConfirmarContrasena);

        btnRegistrarCuenta = findViewById(R.id.btnRegistrarCuenta);

        auth = FirebaseAuth.getInstance();

        btnRegistrarCuenta.setOnClickListener(v -> {
            String correo = edtRegistrarCorreo.getText().toString().trim();
            String contrasena = edtRegistrarContrasena.getText().toString();
            String confirmar = edtConfirmarContrasena.getText().toString();

            if(correo.isEmpty() || contrasena.isEmpty() || confirmar.isEmpty()) {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if(contrasena.length() < 6) {
                Toast.makeText(this, "La contraseña debe tener minimo 6 caracteres", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!contrasena.equals(confirmar)) {
                Toast.makeText(this, "Las contraseñas deben ser iguales", Toast.LENGTH_SHORT).show();
            }
            else {
                auth.createUserWithEmailAndPassword(correo, contrasena).addOnCompleteListener(this, task -> {
                    if(task.isSuccessful()) {
                        Toast.makeText(this, "Cuenta creada exitosamente", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(RegisterScreenActivity.this, HomeScreenActivity.class);

                        intent.setFlags(intent.FLAG_ACTIVITY_NEW_TASK | intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    }
                    else {
                        Toast.makeText(this, "Error al crear la cuenta", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}