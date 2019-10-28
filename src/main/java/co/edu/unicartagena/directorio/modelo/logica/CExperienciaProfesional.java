/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "t_experiencia_profesional")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CExperienciaProfesional.findAll", query = "SELECT c FROM CExperienciaProfesional c"),
    @NamedQuery(name = "CExperienciaProfesional.findByFechaInicio", query = "SELECT c FROM CExperienciaProfesional c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "CExperienciaProfesional.findByFechaFinal", query = "SELECT c FROM CExperienciaProfesional c WHERE c.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "CExperienciaProfesional.findByIdExperiencia", query = "SELECT c FROM CExperienciaProfesional c WHERE c.idExperiencia = :idExperiencia")})
public class CExperienciaProfesional implements Serializable, Comparable<CExperienciaProfesional> {
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Institucion")
    private String institucion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Fecha_Final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Lob
    @Size(max = 65535)
    @Column(name = "Descripcion")
    private String descripcion;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_Experiencia")
    private Integer idExperiencia;
    @JoinColumn(name = "Id_UsuarioEx", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CUsuario idUsuarioEx;

    public CExperienciaProfesional() {
    }

    public CExperienciaProfesional(Integer idExperiencia) {
        this.idExperiencia = idExperiencia;
    }

    public CExperienciaProfesional(Integer idExperiencia, String institucion, Date fechaInicio, Date fechaFinal) {
        this.idExperiencia = idExperiencia;
        this.institucion = institucion;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getIdExperiencia() {
        return idExperiencia;
    }

    public void setIdExperiencia(Integer idExperiencia) {
        this.idExperiencia = idExperiencia;
    }

    public CUsuario getIdUsuarioEx() {
        return idUsuarioEx;
    }

    public void setIdUsuarioEx(CUsuario idUsuarioEx) {
        this.idUsuarioEx = idUsuarioEx;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idExperiencia != null ? idExperiencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CExperienciaProfesional)) {
            return false;
        }
        CExperienciaProfesional other = (CExperienciaProfesional) object;
        if ((this.idExperiencia == null && other.idExperiencia != null) || (this.idExperiencia != null && !this.idExperiencia.equals(other.idExperiencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CExperienciaProfesional[ idExperiencia=" + idExperiencia + " ]";
    }
    
    @Override
    public int compareTo(CExperienciaProfesional t) {
        if(t.getFechaFinal().before(fechaFinal)){
            return -1;
        } else if(t.getFechaFinal().before(fechaFinal)){
            return 0;
        } else {
            return 1;
        }
    }
}
