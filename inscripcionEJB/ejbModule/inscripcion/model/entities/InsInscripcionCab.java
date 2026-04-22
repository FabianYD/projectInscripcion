package inscripcion.model.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the ins_inscripcion_cab database table.
 * 
 */
@Entity
@Table(name="ins_inscripcion_cab")
@NamedQuery(name="InsInscripcionCab.findAll", query="SELECT i FROM InsInscripcionCab i")
public class InsInscripcionCab implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_inscripcion_cab", unique=true, nullable=false)
	private Integer idInscripcionCab;

	@Column(nullable=false)
	private Boolean aprobado;

	@Temporal(TemporalType.DATE)
	@Column(nullable=false)
	private Date fecha;

	@Column(nullable=false)
	private Boolean pagado;

	@Column(name="valor_total", nullable=false, precision=7, scale=2)
	private BigDecimal valorTotal;

	//bi-directional many-to-one association to InsEstudiante
	@ManyToOne
	@JoinColumn(name="cedula", nullable=false)
	private InsEstudiante insEstudiante;

	//bi-directional many-to-one association to InsInscripcionDet
	@OneToMany(mappedBy="insInscripcionCab", cascade=CascadeType.ALL, fetch=FetchType.EAGER)
	private List<InsInscripcionDet> insInscripcionDets;

	public InsInscripcionCab() {
	}

	public Integer getIdInscripcionCab() {
		return this.idInscripcionCab;
	}

	public void setIdInscripcionCab(Integer idInscripcionCab) {
		this.idInscripcionCab = idInscripcionCab;
	}

	public Boolean getAprobado() {
		return this.aprobado;
	}

	public void setAprobado(Boolean aprobado) {
		this.aprobado = aprobado;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Boolean getPagado() {
		return this.pagado;
	}

	public void setPagado(Boolean pagado) {
		this.pagado = pagado;
	}

	public BigDecimal getValorTotal() {
		return this.valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public InsEstudiante getInsEstudiante() {
		return this.insEstudiante;
	}

	public void setInsEstudiante(InsEstudiante insEstudiante) {
		this.insEstudiante = insEstudiante;
	}

	public List<InsInscripcionDet> getInsInscripcionDets() {
		return this.insInscripcionDets;
	}

	public void setInsInscripcionDets(List<InsInscripcionDet> insInscripcionDets) {
		this.insInscripcionDets = insInscripcionDets;
	}

	public InsInscripcionDet addInsInscripcionDet(InsInscripcionDet insInscripcionDet) {
		getInsInscripcionDets().add(insInscripcionDet);
		insInscripcionDet.setInsInscripcionCab(this);

		return insInscripcionDet;
	}

	public InsInscripcionDet removeInsInscripcionDet(InsInscripcionDet insInscripcionDet) {
		getInsInscripcionDets().remove(insInscripcionDet);
		insInscripcionDet.setInsInscripcionCab(null);

		return insInscripcionDet;
	}

}