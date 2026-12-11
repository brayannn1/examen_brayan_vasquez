package cl.brayan.examen_brayan_vasquez;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder> {

    private ArrayList<ItemCarrito> listaCarrito;
    private TextView txtTotal;

    public CarritoAdapter(ArrayList<ItemCarrito> listaCarrito, TextView txtTotal) {
        this.listaCarrito = listaCarrito;
        this.txtTotal = txtTotal;
        actualizarTotal();
    }

    @NonNull
    @Override
    public CarritoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_carrito, parent, false);

        return new CarritoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull CarritoViewHolder holder, int position) {

        ItemCarrito item = listaCarrito.get(position);
        Producto producto = item.getProducto();

        holder.txtNombre.setText(producto.getNombre());
        holder.txtPrecio.setText("$" + producto.getPrecio());
        holder.txtCantidad.setText(String.valueOf(item.getCantidad()));

        Glide.with(holder.itemView.getContext())
                .load(producto.getImagen())
                .placeholder(R.drawable.apple)
                .error(R.drawable.apple)
                .into(holder.imgProducto);

        holder.btnAumentar.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();

            if(pos != RecyclerView.NO_POSITION) {
                ItemCarrito seleccionado = listaCarrito.get(pos);
                seleccionado.setCantidad(seleccionado.getCantidad() + 1);

                notifyItemChanged(pos);
                actualizarTotal();
            }
        });

        holder.btnDisminuir.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();

            if(pos != RecyclerView.NO_POSITION) {
                ItemCarrito seleccionado = listaCarrito.get(pos);

                if(seleccionado.getCantidad() <= 1) {
                    listaCarrito.remove(pos);
                    notifyItemRemoved(pos);
                }
                else {
                    seleccionado.setCantidad(seleccionado.getCantidad() - 1);
                    notifyItemChanged(pos);
                }
                actualizarTotal();
            }
        });
    }

    private void actualizarTotal() {
        long total = 0;

        for (ItemCarrito item : listaCarrito) {
            total += item.getProducto().getPrecio() * item.getCantidad();
        }

        txtTotal.setText("Total: $" + total);
    }

    @Override
    public int getItemCount() {
        return listaCarrito.size();
    }

    public static class CarritoViewHolder extends RecyclerView.ViewHolder {

        ImageView imgProducto;
        TextView txtNombre, txtPrecio, txtCantidad;
        Button btnAumentar, btnDisminuir;

        public CarritoViewHolder(@NonNull View itemView) {
            super(itemView);

            imgProducto = itemView.findViewById(R.id.imgProductoCarrito);
            txtNombre = itemView.findViewById(R.id.txtNombreCarrito);
            txtPrecio = itemView.findViewById(R.id.txtPrecioCarrito);
            txtCantidad = itemView.findViewById(R.id.txtCantidad);

            btnAumentar = itemView.findViewById(R.id.btnAumentar);
            btnDisminuir = itemView.findViewById(R.id.btnDisminuir);
        }
    }
}
