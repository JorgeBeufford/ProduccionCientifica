/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Entity
@Table(name = "tu_grupo_patente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoPatente.findAll", query = "SELECT c FROM CuGrupoPatente c"),
    @NamedQuery(name = "CuGrupoPatente.findByIdGPA", query = "SELECT c FROM CuGrupoPatente c WHERE c.idGPA = :idGPA")})
public class CuGrupoPatente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GPA")
    private Integer idGPA;
    @JoinColumn(name = "Id_GrupoGPA", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoGPA;
    @JoinColumn(name = "Id_PatenteGPA", referencedColumnName = "NumPatente")
    @ManyToOne(optional = false)
    private CPatente idPatenteGPA;

    public CuGrupoPatente() {
    }

    public CuGrupoPatente(Integer idGPA, CGrupoDeInvestigacion idGrupoGPA, CPatente idPatenteGPA) {
        this.idGPA = idGPA;
        this.idGrupoGPA = idGrupoGPA;
        this.idPatenteGPA = idPatenteGPA;
    }

    public CuGrupoPatente(Integer idGPA) {
        this.idGPA = idGPA;
    }

    public Integer getIdGPA() {
        return idGPA;
    }

    public void setIdGPA(Integer idGPA) {
        this.idGPA = idGPA;
    }

    public CGrupoDeInvestigacion getIdGrupoGPA() {
        return idGrupoGPA;
    }

    public void setIdGrupoGPA(CGrupoDeInvestigacion idGrupoGPA) {
        this.idGrupoGPA = idGrupoGPA;
    }

    public CPatente getIdPatenteGPA() {
        return idPatenteGPA;
    }

    public void setIdPatenteGPA(CPatente idPatenteGPA) {
        this.idPatenteGPA = idPatenteGPA;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGPA != null ? idGPA.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoPatente)) {
            return false;
        }
        CuGrupoPatente other = (CuGrupoPatente) object;
        if ((this.idGPA == null && other.idGPA != null) || (this.idGPA != null && !this.idGPA.equals(other.idGPA))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoPatente[ idGPA=" + idGPA + " ]";
    }
    
}
