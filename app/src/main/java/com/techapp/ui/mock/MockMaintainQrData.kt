package com.techapp.ui.mock

import com.techapp.models.EvidenciaItem
import com.techapp.models.HistorialItem
import com.techapp.models.OrdenServicio
import com.techapp.models.RefaccionRegistroItem
import com.techapp.models.RefaccionUsada
import com.techapp.models.TrabajoDetalleItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object MockMaintainQrData {

    data class ActividadItem(
        val id: Int,
        val titulo: String,
        val descripcion: String,
        val fecha: String
    )

    data class NotificacionItem(
        val id: Int,
        val titulo: String,
        val mensaje: String,
        val fecha: String,
        val tipo: String
    )

    data class QrScanItem(
        val id: Int,
        val ordenId: Int,
        val equipo: String,
        val serie: String,
        val fecha: String,
        val origen: String
    )

    val ordenes = listOf(
        OrdenServicio(
            id = 1,
            folio = "MQ-2401",
            cliente = "Industrial Nova",
            equipo = "Impresora Zebra",
            marca = "Zebra",
            modelo = "ZT230",
            numeroSerie = "ZB-001-2401",
            problemaReportado = "No imprime etiquetas",
            estado = "pendiente",
            prioridad = "alta",
            fechaIngreso = "27 Mar 2026",
            fechaEstimada = "28 Mar 2026",
            diagnostico = null,
            observaciones = "Pendiente de revision inicial"
        ),
        OrdenServicio(
            id = 2,
            folio = "MQ-2402",
            cliente = "Logistica Atlas",
            equipo = "Laptop Dell",
            marca = "Dell",
            modelo = "Latitude 5420",
            numeroSerie = "DL-5420-7781",
            problemaReportado = "No enciende",
            estado = "en_diagnostico",
            prioridad = "media",
            fechaIngreso = "26 Mar 2026",
            fechaEstimada = "29 Mar 2026",
            diagnostico = "Falla en fuente interna",
            observaciones = "En espera de validacion"
        ),
        OrdenServicio(
            id = 3,
            folio = "MQ-2403",
            cliente = "Grupo Delta",
            equipo = "Handheld Scanner",
            marca = "Honeywell",
            modelo = "EDA52",
            numeroSerie = "HW-EDA52-990",
            problemaReportado = "Pantalla congelada",
            estado = "en_reparacion",
            prioridad = "alta",
            fechaIngreso = "25 Mar 2026",
            fechaEstimada = "30 Mar 2026",
            diagnostico = "Cambio de flex de display",
            observaciones = "Proceso activo"
        ),
        OrdenServicio(
            id = 4,
            folio = "MQ-2404",
            cliente = "ServiMarket",
            equipo = "Terminal POS",
            marca = "Elo",
            modelo = "PayPoint Plus",
            numeroSerie = "ELO-PP-113",
            problemaReportado = "Puerto USB danado",
            estado = "finalizado",
            prioridad = "baja",
            fechaIngreso = "22 Mar 2026",
            fechaEstimada = "24 Mar 2026",
            diagnostico = "Se reemplazo puerto USB",
            observaciones = "Listo para entrega"
        ),
        OrdenServicio(
            id = 5,
            folio = "MQ-2405",
            cliente = "Almacen Central",
            equipo = "Tablet Samsung",
            marca = "Samsung",
            modelo = "Tab Active 3",
            numeroSerie = "SM-TA3-441",
            problemaReportado = "No carga bateria",
            estado = "pendiente",
            prioridad = "media",
            fechaIngreso = "27 Mar 2026",
            fechaEstimada = "31 Mar 2026",
            diagnostico = null,
            observaciones = "Pendiente de asignacion"
        )
    )

    private val trabajosPorOrden = mutableMapOf(
        1 to mutableListOf(
            TrabajoDetalleItem(
                id = 101,
                ordenId = 1,
                titulo = "Recepcion inicial",
                descripcion = "Se documento la condicion general del equipo y se reviso su ingreso.",
                tecnico = "Luis Ramirez",
                fecha = "27 Mar 2026 09:10",
                resultado = "Equipo recibido para revision visual.",
                evidencias = listOf(
                    EvidenciaItem(
                        id = 1001,
                        trabajoId = 101,
                        nombre = "Frente del equipo",
                        origen = "Mock camara",
                        fecha = "27 Mar 2026 09:12",
                        imageResId = android.R.drawable.ic_menu_camera
                    )
                ),
                refaccionesUsadas = emptyList()
            ),
            TrabajoDetalleItem(
                id = 102,
                ordenId = 1,
                titulo = "Limpieza de sensores",
                descripcion = "Se limpio el sensor principal y se verifico el arrastre de etiquetas.",
                tecnico = "Luis Ramirez",
                fecha = "27 Mar 2026 12:40",
                resultado = "Mejora parcial en lectura.",
                evidencias = listOf(
                    EvidenciaItem(
                        id = 1002,
                        trabajoId = 102,
                        nombre = "Sensor con suciedad",
                        origen = "Mock galeria",
                        fecha = "27 Mar 2026 12:41",
                        imageResId = android.R.drawable.ic_menu_gallery
                    ),
                    EvidenciaItem(
                        id = 1003,
                        trabajoId = 102,
                        nombre = "Sensor limpio",
                        origen = "Mock camara",
                        fecha = "27 Mar 2026 12:46",
                        imageResId = android.R.drawable.ic_menu_camera
                    )
                ),
                refaccionesUsadas = listOf(
                    RefaccionRegistroItem(
                        id = 5001,
                        nombre = "Paquete de limpieza",
                        cantidad = 1,
                        observacion = "Uso interno"
                    )
                )
            )
        ),
        3 to mutableListOf(
            TrabajoDetalleItem(
                id = 301,
                ordenId = 3,
                titulo = "Cambio de flex de display",
                descripcion = "Se reemplazo el flex principal y se realizo prueba de encendido.",
                tecnico = "Carlos Vega",
                fecha = "26 Mar 2026 10:30",
                resultado = "Equipo en observacion para validar estabilidad.",
                evidencias = listOf(
                    EvidenciaItem(
                        id = 3001,
                        trabajoId = 301,
                        nombre = "Flex retirado",
                        origen = "Mock camara",
                        fecha = "26 Mar 2026 10:12",
                        imageResId = android.R.drawable.ic_menu_camera
                    ),
                    EvidenciaItem(
                        id = 3002,
                        trabajoId = 301,
                        nombre = "Prueba de encendido",
                        origen = "Mock galeria",
                        fecha = "26 Mar 2026 10:31",
                        imageResId = android.R.drawable.ic_menu_gallery
                    )
                ),
                refaccionesUsadas = listOf(
                    RefaccionRegistroItem(
                        id = 5002,
                        nombre = "Flex display EDA52",
                        cantidad = 1,
                        observacion = "Refaccion nueva"
                    )
                )
            )
        )
    )

    private val actividadReciente = mutableListOf(
        ActividadItem(
            id = 1,
            titulo = "Consulta de orden",
            descripcion = "Se reviso el detalle de la orden MQ-2403.",
            fecha = "28 Mar 2026 09:20"
        ),
        ActividadItem(
            id = 2,
            titulo = "Registro tecnico",
            descripcion = "Se agrego evidencia local a un trabajo del scanner Honeywell.",
            fecha = "28 Mar 2026 10:05"
        )
    )

    private val notificacionesSistema = mutableListOf(
        NotificacionItem(
            id = 1,
            titulo = "Servicio finalizado",
            mensaje = "La orden MQ-2404 quedo lista para entrega.",
            fecha = "27 Mar 2026 17:45",
            tipo = "importante"
        ),
        NotificacionItem(
            id = 2,
            titulo = "Evidencia registrada",
            mensaje = "Se guardo una evidencia local en la orden MQ-2403.",
            fecha = "28 Mar 2026 10:06",
            tipo = "info"
        )
    )

    private val historialQr = mutableListOf(
        QrScanItem(
            id = 1,
            ordenId = 3,
            equipo = "Handheld Scanner Honeywell EDA52",
            serie = "HW-EDA52-990",
            fecha = "28 Mar 2026 09:12",
            origen = "QR"
        ),
        QrScanItem(
            id = 2,
            ordenId = 1,
            equipo = "Impresora Zebra ZT230",
            serie = "ZB-001-2401",
            fecha = "28 Mar 2026 08:40",
            origen = "Manual"
        )
    )

    fun filtrarOrdenes(filtro: String): List<OrdenServicio> {
        return when (filtro) {
            "pendientes" -> ordenes.filter { it.estado == "pendiente" }
            "en_proceso" -> ordenes.filter { it.estado == "en_diagnostico" || it.estado == "en_reparacion" }
            "finalizadas" -> ordenes.filter { it.estado == "finalizado" }
            "diagnostico" -> ordenes.filter { it.estado == "en_diagnostico" }
            "reparacion" -> ordenes.filter { it.estado == "en_reparacion" }
            else -> ordenes
        }
    }

    fun buscarPorSerie(serie: String): OrdenServicio? {
        return ordenes.firstOrNull { it.numeroSerie.equals(serie.trim(), ignoreCase = true) }
    }

    fun buscarEquipos(query: String): List<OrdenServicio> {
        val term = query.trim()
        if (term.isBlank()) return ordenes
        return ordenes.filter { orden ->
            orden.cliente.contains(term, true) ||
                orden.equipo.contains(term, true) ||
                (orden.marca?.contains(term, true) == true) ||
                (orden.modelo?.contains(term, true) == true) ||
                (orden.numeroSerie?.contains(term, true) == true)
        }
    }

    fun getHistorialTrabajos(ordenId: Int): List<HistorialItem> {
        return trabajosPorOrden[ordenId].orEmpty()
            .sortedByDescending { it.id }
            .map { trabajo ->
                HistorialItem(
                    id = trabajo.id,
                    accion = trabajo.titulo,
                    descripcion = trabajo.descripcion,
                    tecnico = trabajo.tecnico,
                    fecha = trabajo.fecha,
                    evidencias = trabajo.evidencias,
                    refacciones = trabajo.refaccionesUsadas
                )
            }
    }

    fun getTrabajoDetalle(ordenId: Int, trabajoId: Int): TrabajoDetalleItem? {
        return trabajosPorOrden[ordenId].orEmpty().firstOrNull { it.id == trabajoId }
    }

    fun getRefaccionesUsadas(ordenId: Int): List<RefaccionUsada> {
        return trabajosPorOrden[ordenId].orEmpty()
            .flatMap { it.refaccionesUsadas }
            .mapIndexed { index, refaccion ->
                RefaccionUsada(
                    id = index + 1,
                    refaccionId = index + 1,
                    nombre = refaccion.nombre,
                    cantidad = refaccion.cantidad,
                    precio = 0.0
                )
            }
    }

    fun crearRegistroTecnico(
        ordenId: Int,
        comentario: String,
        evidenciaUris: List<String>,
        refacciones: List<RefaccionRegistroItem>,
        tecnico: String = "Tecnico demo"
    ): TrabajoDetalleItem {
        val trabajoId = nextTrabajoId()
        val fecha = nowLabel()
        val evidencias = evidenciaUris.mapIndexed { index, uri ->
            EvidenciaItem(
                id = nextEvidenciaId() + index,
                trabajoId = trabajoId,
                nombre = "Evidencia ${index + 1}",
                origen = "Registro local",
                fecha = fecha,
                comentario = comentario,
                imageUri = uri
            )
        }
        val refaccionesNormalizadas = refacciones.mapIndexed { index, refaccion ->
            refaccion.copy(id = nextRefaccionId() + index)
        }
        val nuevoTrabajo = TrabajoDetalleItem(
            id = trabajoId,
            ordenId = ordenId,
            titulo = if (refaccionesNormalizadas.isEmpty()) "Registro tecnico" else "Registro tecnico con refacciones",
            descripcion = comentario,
            tecnico = tecnico,
            fecha = fecha,
            resultado = comentario,
            evidencias = evidencias,
            refaccionesUsadas = refaccionesNormalizadas
        )

        val trabajos = trabajosPorOrden.getOrPut(ordenId) { mutableListOf() }
        trabajos.add(0, nuevoTrabajo)
        registrarActividad(
            "Registro tecnico",
            "Se agrego evidencia y comentario en la orden ${folioDeOrden(ordenId)}."
        )
        registrarNotificacion(
            "Evidencia registrada",
            "Se guardo un nuevo registro tecnico en la orden ${folioDeOrden(ordenId)}.",
            "info"
        )
        return nuevoTrabajo
    }

    fun registrarUsoRefaccion(ordenId: Int, nombre: String, cantidad: Int) {
        registrarActividad(
            "Refaccion registrada",
            "Se uso $nombre x$cantidad en la orden ${folioDeOrden(ordenId)}."
        )
        registrarNotificacion(
            "Refaccion agregada",
            "Se registro $nombre x$cantidad en la orden ${folioDeOrden(ordenId)}.",
            "importante"
        )
    }

    fun registrarFinalizacionServicio(ordenId: Int) {
        registrarActividad(
            "Servicio finalizado",
            "Se cerro la orden ${folioDeOrden(ordenId)} desde la app."
        )
        registrarNotificacion(
            "Servicio finalizado",
            "La orden ${folioDeOrden(ordenId)} se marco como finalizada.",
            "importante"
        )
    }

    fun getActividadReciente(): List<ActividadItem> = actividadReciente.toList()

    fun getNotificacionesSistema(): List<NotificacionItem> = notificacionesSistema.toList()

    fun getHistorialQr(): List<QrScanItem> = historialQr.toList()

    fun getUltimosEscaneos(limit: Int = 3): List<QrScanItem> = historialQr.take(limit)

    fun registrarQrConsulta(orden: OrdenServicio, origen: String) {
        historialQr.add(
            0,
            QrScanItem(
                id = nextQrScanId(),
                ordenId = orden.id,
                equipo = listOfNotNull(orden.equipo, orden.marca, orden.modelo).joinToString(" "),
                serie = orden.numeroSerie ?: "N/A",
                fecha = nowLabel(),
                origen = origen
            )
        )
        registrarActividad(
            "Consulta QR",
            "Se consulto ${orden.equipo} (${orden.folio}) desde $origen."
        )
    }

    private fun registrarActividad(titulo: String, descripcion: String) {
        actividadReciente.add(
            0,
            ActividadItem(
                id = nextActividadId(),
                titulo = titulo,
                descripcion = descripcion,
                fecha = nowLabel()
            )
        )
    }

    private fun registrarNotificacion(titulo: String, mensaje: String, tipo: String) {
        notificacionesSistema.add(
            0,
            NotificacionItem(
                id = nextNotificacionId(),
                titulo = titulo,
                mensaje = mensaje,
                fecha = nowLabel(),
                tipo = tipo
            )
        )
    }

    private fun nextTrabajoId(): Int {
        return trabajosPorOrden.values.flatten().maxOfOrNull { it.id }?.plus(1) ?: 1
    }

    private fun nextEvidenciaId(): Int {
        return trabajosPorOrden.values.flatten()
            .flatMap { it.evidencias }
            .maxOfOrNull { it.id }
            ?.plus(1)
            ?: 1
    }

    private fun nextRefaccionId(): Int {
        return trabajosPorOrden.values.flatten()
            .flatMap { it.refaccionesUsadas }
            .maxOfOrNull { it.id }
            ?.plus(1)
            ?: 1
    }

    private fun nextActividadId(): Int {
        return actividadReciente.maxOfOrNull { it.id }?.plus(1) ?: 1
    }

    private fun nextNotificacionId(): Int {
        return notificacionesSistema.maxOfOrNull { it.id }?.plus(1) ?: 1
    }

    private fun nextQrScanId(): Int {
        return historialQr.maxOfOrNull { it.id }?.plus(1) ?: 1
    }

    private fun folioDeOrden(ordenId: Int): String {
        return ordenes.firstOrNull { it.id == ordenId }?.folio ?: "#$ordenId"
    }

    private fun nowLabel(): String {
        return SimpleDateFormat("dd MMM yyyy HH:mm", Locale("es", "MX")).format(Date())
    }
}
