package com.techapp.ui.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.techapp.databinding.FragmentOrdenDetalleBinding
import com.techapp.utils.Resource

class OrdenDetalleFragment : Fragment() {

    private var _binding: FragmentOrdenDetalleBinding? = null
    private val binding get() = _binding!!
    private val args: OrdenDetalleFragmentArgs by navArgs()
    private val viewModel: OrdenDetalleViewModel by viewModels {
        OrdenDetalleViewModelFactory(requireContext())
    }

    private lateinit var historialAdapter: HistorialAdapter
    private lateinit var refaccionesAdapter: RefaccionesUsadasAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrdenDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupLists()
        viewModel.loadDetalle(args.ordenId)
        setupButtons()
        observeDetalle()
        observeActions()
    }

    private fun setupLists() {
        historialAdapter = HistorialAdapter { item ->
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToTrabajoDetalleFragment(
                    ordenId = args.ordenId,
                    trabajoId = item.id,
                    trabajoTitulo = item.accion,
                    trabajoDescripcion = item.descripcion,
                    trabajoTecnico = item.tecnico,
                    trabajoFecha = item.fecha
                )
            findNavController().navigate(action)
        }
        refaccionesAdapter = RefaccionesUsadasAdapter()

        binding.rvHistorial.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = historialAdapter
        }

        binding.rvRefaccionesUsadas.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = refaccionesAdapter
        }
    }

    private fun setupButtons() {
        binding.btnDiagnostico.setOnClickListener {
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToRegistroEvidenciaFragment(args.ordenId)
            findNavController().navigate(action)
        }

        binding.btnRefacciones.setOnClickListener {
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToRefaccionesFragment(args.ordenId)
            findNavController().navigate(action)
        }

        binding.btnFinalizar.setOnClickListener {
            showConfirmFinalizarDialog()
        }
    }

    private fun showConfirmFinalizarDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Finalizar servicio")
            .setMessage("Confirmas que la reparacion esta completa?")
            .setPositiveButton("Si, finalizar") { _, _ ->
                val action = OrdenDetalleFragmentDirections
                    .actionOrdenDetalleFragmentToFinalizarFragment(args.ordenId)
                findNavController().navigate(action)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun observeDetalle() {
        viewModel.detalleState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressDetalle.visibility = View.VISIBLE

                is Resource.Success -> {
                    binding.progressDetalle.visibility = View.GONE

                    resource.data?.orden?.let { orden ->
                        binding.apply {
                            tvFolioDetalle.text = "Folio ${orden.folio}"
                            tvClienteDetalle.text = orden.cliente
                            tvEstadoDetalle.text = orden.estado.replace("_", " ").uppercase()
                            tvPrioridadDetalle.text = "PRIORIDAD ${orden.prioridad.uppercase()}"
                            tvFechaDetalle.text = "Ingreso: ${orden.fechaIngreso}"
                            tvFechaEstimadaDetalle.text =
                                "Fecha estimada: ${orden.fechaEstimada ?: "No definida"}"
                            tvEquipoDetalle.text = listOfNotNull(
                                orden.equipo,
                                orden.marca?.takeIf { it.isNotBlank() },
                                orden.modelo?.takeIf { it.isNotBlank() }
                            ).joinToString(" • ")
                            tvSerieDetalle.text = "Serie: ${orden.numeroSerie ?: "N/A"}"
                            tvProblemaDetalle.text = orden.problemaReportado
                            tvDiagnosticoDetalle.text =
                                orden.diagnostico ?: "Sin diagnostico registrado"
                            tvObservacionesDetalle.text =
                                orden.observaciones ?: "Sin observaciones registradas"
                        }
                    }

                    val historial = resource.data?.historial ?: emptyList()
                    historialAdapter.submitList(historial)
                    binding.tvHistorialEmpty.visibility =
                        if (historial.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvHistorial.visibility =
                        if (historial.isEmpty()) View.GONE else View.VISIBLE
                    binding.btnDiagnostico.isEnabled = true

                    val refacciones = resource.data?.refacciones ?: emptyList()
                    refaccionesAdapter.submitList(refacciones)
                    binding.tvRefaccionesEmpty.visibility =
                        if (refacciones.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvRefaccionesUsadas.visibility =
                        if (refacciones.isEmpty()) View.GONE else View.VISIBLE
                }

                is Resource.Error -> {
                    binding.progressDetalle.visibility = View.GONE
                    binding.btnDiagnostico.isEnabled = true
                    binding.tvHistorialEmpty.visibility = View.VISIBLE
                    binding.tvRefaccionesEmpty.visibility = View.VISIBLE
                    binding.rvHistorial.visibility = View.GONE
                    binding.rvRefaccionesUsadas.visibility = View.GONE
                }
            }
        }
    }

    private fun observeActions() {
        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle
        savedStateHandle
            ?.getLiveData<Boolean>("refresh")
            ?.observe(viewLifecycleOwner) { refresh ->
                if (refresh == true) {
                    viewModel.loadDetalle(args.ordenId)
                    savedStateHandle["refresh"] = false
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
