package com.example.flatmatehub

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel de la pantalla principal ([MainActivity]).
 * Separa la lògica de negoci i l'estat del llistat respecte de la interfície d'usuari,
 * aplicant els filtres multicriteri i conservant les dades davant rotacions de pantalla.
 */
class MainViewModel : ViewModel() {
    private val _itemsFiltrados = MutableLiveData<List<ItemPiso>>(emptyList())
    /** Llista observable amb els elements del pis actual ja filtrats. */
    val itemsFiltrados: LiveData<List<ItemPiso>> get() = _itemsFiltrados

    private var filtroTipo: TipoItem? = null
    private var filtroTexto: String = ""
    private var soloPendientes: Boolean = false

    init {
        recargarDatos()
    }
    /**
     * Obté els elements del pis actiu des de [FlatmateRepository], aplica de manera
     * combinada els filtres vigents (categoria, estat pendent i cerca per text)
     * i publica una nova llista a [_itemsFiltrados] per refrescar la vista.
     */
    fun recargarDatos() {
        val base = FlatmateRepository.obtenerItemsDelPisoActual()
        val resultado = base.filter { item ->
            val cumpleTipo = filtroTipo == null || item.tipo == filtroTipo
            val cumpleEstado = !soloPendientes || !item.completado
            val cumpleTexto = filtroTexto.isBlank() ||
                    item.titulo.contains(filtroTexto, ignoreCase = true) ||
                    item.asignadoA.contains(filtroTexto, ignoreCase = true)

            cumpleTipo && cumpleEstado && cumpleTexto
        }
        _itemsFiltrados.value = resultado.map { it.copy() }
    }
    /**
     * Actualitza el filtre per categoria i refresca la llista visible.
     *
     * @param tipo [TipoItem.TAREA], [TipoItem.GASTO] o `null` per mostrar-los tots.
     */
    fun setFiltroTipo(tipo: TipoItem?) {
        filtroTipo = tipo
        recargarDatos()
    }
    /**
     * Actualitza el text de cerca per filtrar per títol o persona assignada.
     *
     * @param texto Cadena introduïda per l'usuari al cercador.
     */
    fun setFiltroTexto(texto: String) {
        filtroTexto = texto.trim()
        recargarDatos()
    }
    /**
     * Activa o desactiva el filtre que oculta els elements ja completats.
     *
     * @param activar `true` per mostrar només pendents, `false` per incloure completats.
     */
    fun setSoloPendientes(activar: Boolean) {
        soloPendientes = activar
        recargarDatos()
    }
    /**
     * Elimina un element a través de [FlatmateRepository] i actualitza el llistat observable.
     *
     * @param item Element [ItemPiso] que s'ha d'eliminar.
     */
    fun eliminarItem(item: ItemPiso) {
        FlatmateRepository.eliminarItemPorId(item.id)
        recargarDatos()
    }
    /**
     * Alterna l'estat completat/pendent d'un element i actualitza el llistat observable.
     *
     * @param item Element [ItemPiso] l'estat del qual es vol modificar.
     * @return El nou estat (`true` si queda completat, `false` si queda pendent) o `null` si falla.
     */
    fun toggleCompletado(item: ItemPiso): Boolean? {
        val actualizado = FlatmateRepository.toggleCompletadoPorId(item.id)
        recargarDatos()
        return actualizado?.completado
    }
}