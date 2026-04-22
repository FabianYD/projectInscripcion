package inscripcion.controller;

import java.math.BigDecimal;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

import inscripcion.controller.util.JSFUtils;
import inscripcion.model.entities.InsCurso;
import inscripcion.model.entities.InsEstudiante;
import inscripcion.model.entities.InsInscripcionCab;
import inscripcion.model.manager.ManagerInscripciones;

@Named
@SessionScoped
public class BeanInscripcion implements Serializable {
	private static final long serialVersionUID = 1L;
	@EJB
	private ManagerInscripciones mInscripciones;
	private InsEstudiante estudiante;
	private InsInscripcionCab cabecera;
	private List<InsCurso> listaCursos;
	private List<InsInscripcionCab> listaInscripcionesEstudiante;
	private int idCursoSeleccionado;
	private InsInscripcionCab inscripcionSeleccionada;

	public BeanInscripcion() {

	}

	@PostConstruct
	public void inicializar() {
		estudiante = new InsEstudiante();
	}

	public String actionRegistrarEstudiante() {
		try {
			mInscripciones.registrarEstudiante(estudiante);
			JSFUtils.crearMensajeInfo("Estudiante registrado");
		} catch (Exception e) {
			JSFUtils.crearMensajeWarning("El estudiante ya fue registrado anteriormente.");
			e.printStackTrace();
		}
		listaCursos = mInscripciones.findCursosActivos();
		return "seleccion";
	}

	public void actionListenerAdicionarCurso() {
		try {
			cabecera = mInscripciones.adicionarCurso(cabecera, estudiante, idCursoSeleccionado);
		} catch (Exception e) {
			JSFUtils.crearMensajeError(e.getMessage());
			e.printStackTrace();
		}
	}

	public String actionRegistrarInscripcion() {
		try {
			mInscripciones.registrarInscripcion(cabecera);
			listaInscripcionesEstudiante = mInscripciones.findInscripcionCabByEstudiante(estudiante.getCedula());
			return "inscripciones";
		} catch (Exception e) {
			JSFUtils.crearMensajeError(e.getMessage());
			e.printStackTrace();
			return "";
		}
	}

	public String actionCancelarInscripcion() {
		estudiante = new InsEstudiante();
		cabecera = null;
		return "index";
	}

	public String actionVerInscripcionesEstudiante() {
		listaInscripcionesEstudiante = mInscripciones.findInscripcionCabByEstudiante(estudiante.getCedula());
		return "inscripciones";
	}

	public void actionListenerActualizarListaInscripcionesEstudiante() {
		listaInscripcionesEstudiante = mInscripciones.findInscripcionCabByEstudiante(estudiante.getCedula());
	}

	public String actionVerDetalle(InsInscripcionCab inscripcionCab) {
		inscripcionSeleccionada = inscripcionCab;
		return "pago";
	}

	public void actionListenerPagarInscripcion() {
		try {
			mInscripciones.pagarInscripcion(inscripcionSeleccionada.getIdInscripcionCab());
			JSFUtils.crearMensajeInfo("Pago realizado con éxito.");
		} catch (Exception e) {
			JSFUtils.crearMensajeError(e.getMessage());
			e.printStackTrace();
		}
	}

	public InsEstudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(InsEstudiante estudiante) {
		this.estudiante = estudiante;
	}

	public InsInscripcionCab getCabecera() {
		if (cabecera == null) {
			cabecera = new InsInscripcionCab();
			cabecera.setInsInscripcionDets(new ArrayList<>());
			cabecera.setValorTotal(BigDecimal.ZERO);
			cabecera.setFecha(new Date());
			cabecera.setAprobado(false);
			cabecera.setPagado(false);
			cabecera.setInsEstudiante(estudiante);
		}
		return cabecera;
	}

	public void setCabecera(InsInscripcionCab cabecera) {
		this.cabecera = cabecera;
	}

	public List<InsCurso> getListaCursos() {
		return listaCursos;
	}

	public void setListaCursos(List<InsCurso> listaCursos) {
		this.listaCursos = listaCursos;
	}

	public List<InsInscripcionCab> getListaInscripcionesEstudiante() {
		return listaInscripcionesEstudiante;
	}

	public void setListaInscripcionesEstudiante(List<InsInscripcionCab> listaInscripcionesEstudiante) {
		this.listaInscripcionesEstudiante = listaInscripcionesEstudiante;
	}

	public int getIdCursoSeleccionado() {
		return idCursoSeleccionado;
	}

	public void setIdCursoSeleccionado(int idCursoSeleccionado) {
		this.idCursoSeleccionado = idCursoSeleccionado;
	}

	public InsInscripcionCab getInscripcionSeleccionada() {
		return inscripcionSeleccionada;
	}

	public void setInscripcionSeleccionada(InsInscripcionCab inscripcionSeleccionada) {
		this.inscripcionSeleccionada = inscripcionSeleccionada;
	}
}
