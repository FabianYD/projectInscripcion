package inscripcion.model.manager;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import inscripcion.model.entities.InsCurso;
import inscripcion.model.entities.InsEstudiante;
import inscripcion.model.entities.InsInscripcionCab;
import inscripcion.model.entities.InsInscripcionDet;

/**
 * Session Bean implementation class ManagerInscripciones
 */
@Stateless
@LocalBean
public class ManagerInscripciones {

    @PersistenceContext
    private EntityManager em;

    /**
     * Default constructor.
     */
    public ManagerInscripciones() {
    }

    /**
     * Registro de nuevos estudiantes.
     * @param estudiante
     * @return la referencia al estudiante creado.
     * @throws Exception
     */
    public InsEstudiante registrarEstudiante(InsEstudiante estudiante) throws Exception {
        if (em.find(InsEstudiante.class, estudiante.getCedula()) != null)
            throw new Exception("Ya existe el estudiante.");
        em.persist(estudiante);
        return estudiante;
    }

    /**
     * Consulta de todos los cursos.
     * @return
     */
    public List<InsCurso> findAllCursos() {
        return em.createNamedQuery("InsCurso.findAll", InsCurso.class).getResultList();
    }

    public List<InsCurso> findCursosActivos() {
        Query q = em.createQuery("select c from InsCurso c where c.activo=true order by c.nombre", InsCurso.class);
        return q.getResultList();
    }

    /**
     * Metodo que permite a un estudiante seleccionar uno o varios cursos para crear una inscripcion.
     * @param cabecera
     * @param estudiante
     * @param idCurso
     * @return
     */
    public InsInscripcionCab adicionarCurso(InsInscripcionCab cabecera, InsEstudiante estudiante, int idCurso) throws Exception {
        // comprobar si es el primer curso:
        if (cabecera == null) {
            cabecera = new InsInscripcionCab();
            cabecera.setInsInscripcionDets(new ArrayList<InsInscripcionDet>());
            cabecera.setFecha(new Date());
            cabecera.setAprobado(false);
            cabecera.setPagado(false);
            cabecera.setInsEstudiante(estudiante);
            cabecera.setValorTotal(new BigDecimal(0));
        }
        // adicionamos el curso
        InsCurso curso = em.find(InsCurso.class, idCurso);

        if (curso == null)
            throw new Exception("No existe el curso seleccionado.");
        if (curso.getActivo() == null || curso.getActivo() == false)
            throw new Exception("El curso está inactivo: " + curso.getNombre());
        if (cabecera.getInsInscripcionDets() != null) {
            for (InsInscripcionDet det : cabecera.getInsInscripcionDets()) {
                if (det.getInsCurso() != null && det.getInsCurso().getIdCurso() != null
                        && det.getInsCurso().getIdCurso().intValue() == idCurso)
                    throw new Exception("El curso ya fue seleccionado: " + curso.getNombre());
            }
        }

        cabecera.setValorTotal(cabecera.getValorTotal().add(curso.getPrecio()));
        InsInscripcionDet detalle = new InsInscripcionDet();
        detalle.setInsCurso(curso);
        detalle.setInsInscripcionCab(cabecera);
        cabecera.getInsInscripcionDets().add(detalle);
        return cabecera;
    }

    public void registrarInscripcion(InsInscripcionCab cabecera) throws Exception {
        if (cabecera == null || cabecera.getInsInscripcionDets() == null || cabecera.getInsInscripcionDets().size() == 0)
            throw new Exception("Debe seleccionar por lo menos un curso.");
        for (InsInscripcionDet detalle : cabecera.getInsInscripcionDets()) {
            if (detalle.getInsCurso().getActivo() == false)
                throw new Exception("El curso está inactivo: " + detalle.getInsCurso().getNombre());
        }
        em.persist(cabecera);
    }

    public List<InsInscripcionCab> findInscripcionCabByEstudiante(String cedula) {
        Query q = em.createQuery(
                "select o from InsInscripcionCab o where o.insEstudiante.cedula=:cedula order by o.idInscripcionCab",
                InsInscripcionCab.class);
        q.setParameter("cedula", cedula);
        return q.getResultList();
    }

    /**
     * Consulta de todas las inscripciones sin aprobacion
     * @return
     */
    public List<InsInscripcionCab> findInscripcionCabWithoutApproval() {
        Query q = em.createQuery(
                "select o from InsInscripcionCab o where o.aprobado=false order by o.idInscripcionCab",
                InsInscripcionCab.class);
        return q.getResultList();
    }

    /**
     * Permite a un coordinador aprobar una inscripcion
     * @param idInscripcionCab
     * @throws Exception
     */
    public void aprobarInscripcion(int idInscripcionCab) throws Exception {
        InsInscripcionCab cabecera = em.find(InsInscripcionCab.class, idInscripcionCab);
        if (cabecera.getAprobado())
            throw new Exception("Ya fue aprobada la inscripcion");
        cabecera.setAprobado(true);
        em.merge(cabecera);
    }

    public void pagarInscripcion(int idInscripcionCab) throws Exception {
        InsInscripcionCab cabecera = em.find(InsInscripcionCab.class, idInscripcionCab);
        if (cabecera.getPagado())
            throw new Exception("Ya fue pagada la inscripcion");
        if (cabecera.getAprobado() == false)
            throw new Exception("No puede pagar una inscripción que no ha sido aprobada.");
        cabecera.setPagado(true);
        em.merge(cabecera);
    }
}
