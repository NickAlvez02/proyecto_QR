package com.techapp.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.techapp.databinding.FragmentDashboardBinding
import com.techapp.ui.mock.MockMaintainQrData
import com.techapp.ui.orders.OrdenesAdapter
import com.techapp.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private lateinit var agendaAdapter: OrdenesAdapter
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())
        setupRecyclerView()
        setupHeaderAccess()
        renderMockData()
    }

    private fun setupRecyclerView() {
        agendaAdapter = OrdenesAdapter { orden ->
            val action = DashboardFragmentDirections.actionDashboardToOrdenDetalle(orden.id)
            findNavController().navigate(action)
        }
        binding.rvAgenda.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAgenda.adapter = agendaAdapter
    }

    private fun setupHeaderAccess() {
        binding.cardAvatarDash.setOnClickListener {
            findNavController().navigate(com.techapp.R.id.nav_perfil)
        }
    }

    private fun renderMockData() {
        val ordenes = MockMaintainQrData.ordenes
        binding.countPendientes.text = ordenes.count { it.estado == "pendiente" }.toString()
        binding.countProceso.text = ordenes.count {
            it.estado == "en_diagnostico" || it.estado == "en_reparacion"
        }.toString()
        binding.countFinalizadas.text = ordenes.count { it.estado == "finalizado" }.toString()
        agendaAdapter.submitList(ordenes.filter { it.estado != "finalizado" }.take(4))

        lifecycleScope.launch {
            val nombre = sessionManager.tecnicoNombre.first()?.takeIf { it.isNotBlank() }
                ?: "Tecnico MaintainQR"
            val usuario = sessionManager.tecnicoUsuario.first()?.takeIf { it.isNotBlank() }
                ?: "tech.${nombre.lowercase().replace(" ", ".")}"
            val tecnicoId = sessionManager.tecnicoId.first()
            val pendientes = ordenes.count { it.estado == "pendiente" }
            val enProceso = ordenes.count {
                it.estado == "en_diagnostico" || it.estado == "en_reparacion"
            }

            binding.tvWelcome.text = "Hola, ${nombre.substringBefore(" ")}"
            binding.tvWelcomeSub.text = "Tienes $enProceso equipos en proceso y $pendientes pendientes"
            binding.tvDashboardMeta.text = tecnicoId?.let { "$usuario • ID $it" } ?: usuario
            binding.tvAvatarDash.text = initialsFromName(nombre)
        }
    }

    private fun initialsFromName(name: String): String {
        return name.trim()
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .mapNotNull { it.firstOrNull()?.toString() }
            .joinToString("")
            .uppercase()
            .ifBlank { "TM" }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
