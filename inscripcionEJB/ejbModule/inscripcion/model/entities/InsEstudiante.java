package inscripcion.model.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the ins_estudiante database table.
 * 
 */
@Entity
@Table(name="ins_estudiante")
@NamedQuery(name="InsEstudiante.findAll", query="SELECT i FROM InsEstudiante i")
public class InsEstudiante implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(unique=true, nullable=false, length=11)
	private String cedula;

	@Column(nullable=false, length=50)
	private String apellidos;

	@Column(nullable=false, length=50)
	private String nombres;

	//bi-directional many-to-one association to InsInscripcionCab
	@OneToMany(mappedBy="insEstudiante")
	private List<InsInscripcionCab> insInscripcionCabs;

	public InsEstudiante() {
	}

	public String getCedula() {
		return this.cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getApellidos() {
		return this.apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getNombres() {
		return this.nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public List<InsInscripcionCab> getInsInscripcionCabs() {
		return this.insInscripcionCabs;
	}

	public void setInsInscripcionCabs(List<InsInscripcionCab> insInscripcionCabs) {
		this.insInscripcionCabs = insInscripcionCabs;
	}

	public InsInscripcionCab addInsInscripcionCab(InsInscripcionCab insInscripcionCab) {
		getInsInscripcionCabs().add(insInscripcionCab);
		insInscripcionCab.setInsEstudiante(this);

		return insInscripcionCab;
	}

	public InsInscripcionCab removeInsInscripcionCab(InsInscripcionCab insInscripcionCab) {
		getInsInscripcionCabs().remove(insInscripcionCab);
		insInscripcionCab.setInsEstudiante(null);

		return insInscripcionCab;
	}

}