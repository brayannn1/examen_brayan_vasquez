package cl.brayan.examen_brayan_vasquez;

import androidx.fragment.app.FragmentActivity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import cl.brayan.examen_brayan_vasquez.databinding.ActivityMapsScreenBinding;

public class MapsScreenActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMapsScreenBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMapsScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        LatLng ipvg = new LatLng(-36.59001671225764, -72.08215121692159);
        LatLng terminal = new LatLng(-36.61205779483815, -72.10056658304362);
        LatLng chillanViejo = new LatLng(-36.622362476094224, -72.1309405198752);

        mMap.addMarker(new MarkerOptions().position(ipvg).title("sucursal ipvg"));
        mMap.addMarker(new MarkerOptions().position(terminal).title("sucursal terminal de buses"));
        mMap.addMarker(new MarkerOptions().position(chillanViejo).title("sucursal chillan viejo"));

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(ipvg, 12));
    }
}