package cl.brayan.examen_brayan_vasquez;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.bumptech.glide.Glide;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {
    private List<Producto> listaProductos;

    private ArrayList<ItemCarrito> carrito;

    public ProductoAdapter(List<Producto> listaProductos, ArrayList<ItemCarrito> carrito) {
        this.listaProductos = listaProductos;
        this.carrito = carrito;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);

        return new ProductoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {

        Producto producto = listaProductos.get(position);

        holder.txtNombre.setText(producto.getNombre());
        holder.txtCategoria.setText(producto.getCategoria());
        holder.txtPrecio.setText("$" + (producto.getPrecio()));

        Glide.with(holder.itemView.getContext())
                .load(producto.getImagen())
                .placeholder(R.drawable.apple)
                .error(R.drawable.apple)
                .into(holder.imgProducto);

        holder.btnAgregarProducto.setOnClickListener(v -> {
            carrito.add(new ItemCarrito(producto));

            holder.btnAgregarProducto.setText("Agregado");
            holder.btnAgregarProducto.setEnabled(false);

            Toast.makeText(holder.itemView.getContext(), "Producto agregado al carrito", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView txtNombre, txtCategoria, txtPrecio;

        Button btnAgregarProducto;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);

            imgProducto = itemView.findViewById(R.id.imgProducto);
            txtNombre = itemView.findViewById(R.id.txtNombreProducto);
            txtCategoria = itemView.findViewById(R.id.txtCategoriaProducto);
            txtPrecio = itemView.findViewById(R.id.txtPrecioProducto);

            btnAgregarProducto = itemView.findViewById(R.id.btnAgregarProducto);
        }
    }
}
