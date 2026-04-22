package inscripcion.model.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;


/**
 * The persistent class for the ins_curso database table.
 * 
 */
@Entity
@Table(name="ins_curso")
@NamedQuery(name="InsCurso.findAll", query="SELECT i FROM InsCurso i")
public class InsCurso implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_curso", unique=true, nullable=false)
	private Integer idCurso;

	@Column(nullable=false)
	private Boolean activo;

	@Column(nullable=false, length=100)
	private String nombre;

	@Column(nullable=false, precision=7, scale=2)
	private BigDecimal precio;

	//bi-directional many-to-one association to InsInscripcionDet
	@OneToMany(mappedBy="insCurso")
	private List<InsInscripcionDet> insInscripcionDets;

	public InsCurso() {
	}

	public Integer getIdCurso() {
		return this.idCurso;
	}

	public void setIdCurso(Integer idCurso) {
		this.idCurso = idCurso;
	}

	public Boolean getActivo() {
		return this.activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public BigDecimal getPrecio() {
		return this.precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public List<InsInscripcionDet> getInsInscripcionDets() {
		return this.insInscripcionDets;
	}

	public void setInsInscripcionDets(List<InsInscripcionDet> insInscripcionDets) {
		this.insInscripcionDets = insInscripcionDets;
	}

	public InsInscripcionDet addInsInscripcionDet(InsInscripcionDet insInscripcionDet) {
		getInsInscripcionDets().add(insInscripcionDet);
		insInscripcionDet.setInsCurso(this);

		return insInscripcionDet;
	}

	public InsInscripcionDet removeInsInscripcionDet(InsInscripcionDet insInscripcionDet) {
		getInsInscripcionDets().remove(insInscripcionDet);
		insInscripcionDet.setInsCurso(null);

		return insInscripcionDet;
	}

}