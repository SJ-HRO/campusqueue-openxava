package com.udla.campusqueue.actions;

import java.util.*;

import javax.persistence.*;

import org.openxava.actions.*;
import org.openxava.jpa.*;

import com.udla.campusqueue.modelo.*;

public class CallNextTurnAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {

        EntityManager em = XPersistence.getManager();

        Long id = (Long) getView().getValue("id");
        if (id == null) {
            addError("Seleccione una cola");
            return;
        }

        Long colaId;
        Turno turnoActual = em.find(Turno.class, id);

        if (turnoActual != null) {
            if (turnoActual.getCola() == null || turnoActual.getCola().getId() == null) {
                addError("El turno no tiene cola asignada");
                return;
            }
            colaId = turnoActual.getCola().getId();
        } else {
            colaId = id;
        }

        Query q = em.createQuery(
            "select t from Turno t " +
            "where t.cola.id = :cola and t.estado = :estado " +
            "order by t.fechaCreacion asc"
        );
        q.setParameter("cola", colaId);
        q.setParameter("estado", EstadoTurno.EN_ESPERA);
        q.setMaxResults(1);

        @SuppressWarnings("unchecked")
        List<Turno> turnos = q.getResultList();

        if (turnos.isEmpty()) {
            addError("No hay turnos en espera");
            return;
        }

        Turno t = turnos.get(0);
        t.setEstado(EstadoTurno.LLAMADO);
        t.setFechaLlamado(new Date());

        em.flush();
        addMessage("Turno llamado correctamente: " + t.getNumeroTurno());
    }
}
