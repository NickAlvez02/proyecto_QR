package com.techapp.ui.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.techapp.databinding.FragmentOrdenesBinding
import com.techapp.ui.mock.MockMaintainQrData

class OrdenesFragment : Fragment() {

    private var _binding: FragmentOrdenesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: OrdenesAdapter
    private var filtro: String = "todas"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        filtro = arguments?.getString("filtro") ?: "todas"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrdenesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        setupSearch()
        setupSwipeRefresh()
        renderOrders()
    }

    private fun setupRecycler() {
        adapter = OrdenesAdapter { orden ->
            val action = OrdenesFragmentDirections
                .actionOrdenesFragmentToOrdenDetalleFragment(orden.id)
            findNavController().navigate(action)
        }

        binding.rvOrdenes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvOrdenes.adapter = adapter
    }

    private fun setupSearch() {
        binding.etBuscar.addTextChangedListener { texto ->
            adapter.filter(texto.toString())
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            renderOrders()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun renderOrders() {
        val ordenes = MockMaintainQrData.filtrarOrdenes(filtro)
        adapter.submitList(ordenes)
        binding.tvEmpty.visibility = if (ordenes.isEmpty()) View.VISIBLE else View.GONE
        binding.tvContador.text = "${getTituloSegunFiltro(filtro)} • ${ordenes.size} orden(es)"
    }

    private fun getTituloSegunFiltro(filtro: String): String {
        return when (filtro) {
            "pendientes" -> "Órdenes pendientes"
            "en_proceso" -> "Órdenes en proceso"
            "finalizadas" -> "Órdenes finalizadas"
            "diagnostico" -> "Órdenes en diagnóstico"
            "reparacion" -> "Órdenes en reparación"
            else -> "Todas las órdenes"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
