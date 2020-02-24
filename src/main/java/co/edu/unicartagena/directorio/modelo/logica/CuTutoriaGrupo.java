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
@Table(name = "tu_tutoria_grupo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuTutoriaGrupo.findAll", query = "SELECT c FROM CuTutoriaGrupo c"),
    @NamedQuery(name = "CuTutoriaGrupo.findByIdTG", query = "SELECT c FROM CuTutoriaGrupo c WHERE c.idTG = :idTG")})
public class CuTutoriaGrupo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_TG")
    private Integer idTG;
    @JoinColumn(name = "Id_GrupoTG", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoTG;
    @JoinColumn(name = "Id_TutoriaTG", referencedColumnName = "Id_Tutoria")
    @ManyToOne(optional = false)
    private CTutoria idTutoriaTG;

    public CuTutoriaGrupo() {
    }

    public CuTutoriaGrupo(Integer idTG, CGrupoDeInvestigacion idGrupoTG, CTutoria idTutoriaTG) {
        this.idTG = idTG;
        this.idGrupoTG = idGrupoTG;
        this.idTutoriaTG = idTutoriaTG;
    }

    public CuTutoriaGrupo(Integer idTG) {
        this.idTG = idTG;
    }

    public Integer getIdTG() {
        return idTG;
    }

    public void setIdTG(Integer idTG) {
        this.idTG = idTG;
    }

    public CGrupoDeInvestigacion getIdGrupoTG() {
        return idGrupoTG;
    }

    public void setIdGrupoTG(CGrupoDeInvestigacion idGrupoTG) {
        this.idGrupoTG = idGrupoTG;
    }

    public CTutoria getIdTutoriaTG() {
        return idTutoriaTG;
    }

    public void setIdTutoriaTG(CTutoria idTutoriaTG) {
        this.idTutoriaTG = idTutoriaTG;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTG != null ? idTG.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuTutoriaGrupo)) {
            return false;
        }
        CuTutoriaGrupo other = (CuTutoriaGrupo) object;
        if ((this.idTG == null && other.idTG != null) || (this.idTG != null && !this.idTG.equals(other.idTG))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuTutoriaGrupo[ idTG=" + idTG + " ]";
    }
    
}
