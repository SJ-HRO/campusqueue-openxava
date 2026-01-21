package com.udla.campusqueue.actions;

import java.util.*;

import org.openxava.actions.*;
import org.openxava.jpa.*;

import com.udla.campusqueue.modelo.*;

public class MarkAttendedAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {

        Turno turno = (Turno) XPersistence.getManager()
            .find(Turno.class, getView().getValue("id"));

        if (turno == null) {
            addError("Turno no encontrado");
            return;
        }

        if (turno.getEstado() != EstadoTurno.LLAMADO) {
            addError("Solo se puede atender un turno llamado");
            return;
        }

        turno.setEstado(EstadoTurno.ATENDIDO);
        turno.setFechaAtencion(new Date());

        XPersistence.getManager().flush();
        addMessage("Turno atendido");
    }
}
