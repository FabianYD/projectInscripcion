package inscripcion.model.entities;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ins_inscripcion_det database table.
 * 
 */
@Entity
@Table(name="ins_inscripcion_det")
@NamedQuery(name="InsInscripcionDet.findAll", query="SELECT i FROM InsInscripcionDet i")
public class InsInscripcionDet implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_inscripcion_det", unique=true, nullable=false)
	private Integer idInscripcionDet;

	//bi-directional many-to-one association to InsCurso
	@ManyToOne
@JoinColumn(name="id_curso", nullable=false)
	private InsCurso insCurso;

	//bi-directional many-to-one association to InsInscripcionCab
	@ManyToOne
@JoinColumn(name="id_inscripcion_cab", nullable=false)
	private InsInscripcionCab insInscripcionCab;

	public InsInscripcionDet() {
	}

	public Integer getIdInscripcionDet() {
		return this.idInscripcionDet;
	}

	public void setIdInscripcionDet(Integer idInscripcionDet) {
		this.idInscripcionDet = idInscripcionDet;
	}

	public InsCurso getInsCurso() {
		return this.insCurso;
	}

	public void setInsCurso(InsCurso insCurso) {
		this.insCurso = insCurso;
	}

	public InsInscripcionCab getInsInscripcionCab() {
		return this.insInscripcionCab;
	}

	public void setInsInscripcionCab(InsInscripcionCab insInscripcionCab) {
		this.insInscripcionCab = insInscripcionCab;
	}

}