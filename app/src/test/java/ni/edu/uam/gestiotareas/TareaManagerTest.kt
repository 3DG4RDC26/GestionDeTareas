package ni.edu.uam.gestiotareas

import ni.edu.uam.gestiotareas.model.Tarea
import ni.edu.uam.gestiotareas.repository.TareaManager
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class TareaManagerTest {

    private lateinit var manager: TareaManager

    @Before
    fun setup() {
        manager = TareaManager()
    }

    @Test
    fun agregarTarea_incrementaLista() {

        manager.agregarTarea(
            Tarea(1, "Estudiar")
        )

        assertEquals(
            1,
            manager.obtenerTodas().size
        )
    }

    @Test
    fun eliminarTarea_desapareceLista() {

        manager.agregarTarea(
            Tarea(1, "Prueba")
        )

        manager.eliminarTarea(1)

        assertEquals(
            0,
            manager.obtenerTodas().size
        )
    }

    @Test
    fun completarTarea_cambiaEstado() {

        manager.agregarTarea(
            Tarea(1, "Prueba")
        )

        manager.completarTarea(1)

        assertTrue(
            manager.obtenerTodas()[0].completada
        )
    }

    @Test
    fun contarPendientes_retornaValorCorrecto() {

        manager.agregarTarea(
            Tarea(1, "A")
        )

        manager.agregarTarea(
            Tarea(2, "B")
        )

        manager.completarTarea(1)

        assertEquals(
            1,
            manager.contarPendientes()
        )
    }

    @Test
    fun listaVacia_retornaCeroPendientes() {

        assertEquals(
            0,
            manager.contarPendientes()
        )
    }
}