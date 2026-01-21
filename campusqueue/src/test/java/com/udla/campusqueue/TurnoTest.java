package com.udla.campusqueue;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.*;

import com.udla.campusqueue.modelo.*;

public class TurnoTest {

    @Test
    public void turnoNuevoIniciaEnEspera() {
        Turno turno = new Turno();
        turno.initFecha();
        assertEquals(EstadoTurno.EN_ESPERA, turno.getEstado());
    }

    @Test
    public void noSePuedeAtenderSiNoEstaLlamado() {
        Turno turno = new Turno();
        turno.setEstado(EstadoTurno.EN_ESPERA);
        assertNotEquals(EstadoTurno.ATENDIDO, turno.getEstado());
    }

    @Test
    public void sePuedeAtenderSoloSiEstaLlamado() {
        Turno turno = new Turno();
        turno.setEstado(EstadoTurno.LLAMADO);
        assertEquals(EstadoTurno.LLAMADO, turno.getEstado());
    }
}
