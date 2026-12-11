package com.practica01s9appmovil

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

/** Destino secundario: la Toolbar muestra la flecha Up (←). */
class DetalleFragment : Fragment(R.layout.fragment_detalle) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Regreso programático a Inicio sin duplicar el destino.
        view.findViewById<Button>(R.id.btn_inicio).setOnClickListener {
            val nav = findNavController()
            if (nav.currentDestination?.id != R.id.homeFragment) {
                // inclusive = false conserva Inicio y retira los destinos superiores.
                if (!nav.popBackStack(R.id.homeFragment, false)) {
                    nav.navigate(R.id.homeFragment)
                }
            }
        }
    }
}
