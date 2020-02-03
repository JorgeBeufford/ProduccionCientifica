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
@Table(name = "tu_grupo_proyecto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoProyecto.findAll", query = "SELECT c FROM CuGrupoProyecto c"),
    @NamedQuery(name = "CuGrupoProyecto.findByIdGPr", query = "SELECT c FROM CuGrupoProyecto c WHERE c.idGPr = :idGPr")})
public class CuGrupoProyecto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GPr")
    private Integer idGPr;
    @JoinColumn(name = "Id_GrupoGPr", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoGPr;
    @JoinColumn(name = "Id_ProyectoGPr", referencedColumnName = "Id_Proyecto")
    @ManyToOne(optional = false)
    private CProyecto idProyectoGPr;

    public CuGrupoProyecto() {
    }

    public CuGrupoProyecto(Integer idGPr, CGrupoDeInvestigacion idGrupoGPr, CProyecto idProyectoGPr) {
        this.idGPr = idGPr;
        this.idGrupoGPr = idGrupoGPr;
        this.idProyectoGPr = idProyectoGPr;
    }

    public CuGrupoProyecto(Integer idGPr) {
        this.idGPr = idGPr;
    }

    public Integer getIdGPr() {
        return idGPr;
    }

    public void setIdGPr(Integer idGPr) {
        this.idGPr = idGPr;
    }

    public CGrupoDeInvestigacion getIdGrupoGPr() {
        return idGrupoGPr;
    }

    public void setIdGrupoGPr(CGrupoDeInvestigacion idGrupoGPr) {
        this.idGrupoGPr = idGrupoGPr;
    }

    public CProyecto getIdProyectoGPr() {
        return idProyectoGPr;
    }

    public void setIdProyectoGPr(CProyecto idProyectoGPr) {
        this.idProyectoGPr = idProyectoGPr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGPr != null ? idGPr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoProyecto)) {
            return false;
        }
        CuGrupoProyecto other = (CuGrupoProyecto) object;
        if ((this.idGPr == null && other.idGPr != null) || (this.idGPr != null && !this.idGPr.equals(other.idGPr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto[ idGPr=" + idGPr + " ]";
    }
    
}
