package ni.edu.uam.gestiotareas.repository

import ni.edu.uam.gestiotareas.model.Tarea

class TareaManager {

    private val tareas = mutableListOf<Tarea>()

    fun agregarTarea(tarea: Tarea) {
        tareas.add(tarea)
    }

    fun eliminarTarea(id: Int) {
        tareas.removeIf { it.id == id }
    }

    fun completarTarea(id: Int) {
        tareas.find { it.id == id }?.completada = true
    }

    fun obtenerPendientes(): List<Tarea> {
        return tareas.filter { !it.completada }
    }

    fun contarPendientes(): Int {
        return tareas.count { !it.completada }
    }

    fun obtenerTodas(): List<Tarea> {
        return tareas
    }
}