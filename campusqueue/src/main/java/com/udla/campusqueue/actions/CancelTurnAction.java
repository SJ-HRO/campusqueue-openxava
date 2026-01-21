package com.udla.campusqueue.actions;

import javax.persistence.*;

import org.openxava.actions.*;
import org.openxava.jpa.*;

import com.udla.campusqueue.modelo.*;

public class CancelTurnAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {
        EntityManager em = XPersistence.getManager();
        Long turnoId = (Long) getView().getValue("id");
        if (turnoId == null) throw new Exception("Seleccione un turno.");

        Turno t = em.find(Turno.class, turnoId);
        if (t == null) throw new Exception("Turno no encontrado.");

        if (t.getEstado() == EstadoTurno.ATENDIDO) {
            throw new Exception("No se puede cancelar un turno atendido.");
        }

        t.setEstado(EstadoTurno.CANCELADO);
        em.flush();
        addMessage("Turno cancelado: " + t.getNumeroTurno());
    }
}
