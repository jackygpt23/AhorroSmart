package com.example.ahorrosmart.ui.map

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import org.osmdroid.api.IMapController
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import com.example.ahorrosmart.R

class MapFragment : Fragment() {

    private lateinit var map: MapView

    // Inicializa el fragmento de mapa y marcadores
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_map, container, false)

        Configuration.getInstance().load(requireContext(), requireActivity().getPreferences(0))

        map = view.findViewById(R.id.mapView)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setBuiltInZoomControls(true)
        map.setMultiTouchControls(true)

        val mapController: IMapController = map.controller
        mapController.setZoom(15.0)
        val startPoint = GeoPoint(-33.45, -70.66)
        mapController.setCenter(startPoint)

        // 🔹 Agregar 5 puntos personalizados
        addMarker(-33.45, -70.66, "Punto 1", R.drawable.ic_marker_supermarket)
        addMarker(-33.46, -70.64, "Punto 2", R.drawable.ic_marker_bank)
        addMarker(-33.44, -70.68, "Punto 3", R.drawable.ic_marker_pharmacy)
        addMarker(-33.47, -70.65, "Punto 4", R.drawable.ic_marker_supermarket)
        addMarker(-33.48, -70.67, "Punto 5", R.drawable.ic_marker_bank)

        return view
    }

    private fun addMarker(lat: Double, lon: Double, title: String, iconRes: Int) {
        val marker = Marker(map)
        marker.position = GeoPoint(lat, lon)
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        marker.title = title
        marker.icon = resources.getDrawable(iconRes, null)
        map.overlays.add(marker)
    }
}
