package inscripcion.controller;

import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import inscripcion.controller.util.JSFUtils;
import inscripcion.model.entities.InsInscripcionCab;
import inscripcion.model.manager.ManagerInscripciones;

@Named
@SessionScoped
public class BeanAprobacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @EJB
    private ManagerInscripciones minscripcion;
    private List<InsInscripcionCab> listainscripcionPendientesAprobacion;

    public BeanAprobacion() {
    }

    @PostConstruct
    public void inicializar() {
        listainscripcionPendientesAprobacion = minscripcion.findInscripcionCabWithoutApproval();
    }

    public void actionListenerAprobarInscripcion(int idInscripcionCab) {
        try {
            minscripcion.aprobarInscripcion(idInscripcionCab);
            JSFUtils.crearMensajeInfo("Inscripcion aprobada.");
            listainscripcionPendientesAprobacion = minscripcion.findInscripcionCabWithoutApproval();
        } catch (Exception e) {
            JSFUtils.crearMensajeError(e.getMessage());
            e.printStackTrace();
        }
    }

public void actionListenerActualizarLista() {
listainscripcionPendientesAprobacion=minscripcion.findInscripcionCabWithoutApproval();
JSFUtils.crearMensajeInfo("Consultadas "+listainscripcionPendientesAprobacion.size()+" inscripcion pendientes.");
}

    public List<InsInscripcionCab> getListainscripcionPendientesAprobacion() {
        return listainscripcionPendientesAprobacion;
    }

    public void setListainscripcionPendientesAprobacion(List<InsInscripcionCab> listainscripcionPendientesAprobacion) {
        this.listainscripcionPendientesAprobacion = listainscripcionPendientesAprobacion;
    }
}