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
@Table(name = "tu_grupo_publicacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoPublicacion.findAll", query = "SELECT c FROM CuGrupoPublicacion c"),
    @NamedQuery(name = "CuGrupoPublicacion.findByIdGP", query = "SELECT c FROM CuGrupoPublicacion c WHERE c.idGP = :idGP")})
public class CuGrupoPublicacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GP")
    private Integer idGP;
    @JoinColumn(name = "Id_GrupoGP", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoGP;
    @JoinColumn(name = "Id_PublicacionGP", referencedColumnName = "Id_Publicacion")
    @ManyToOne(optional = false)
    private CPublicacionBibliografica idPublicacionGP;

    public CuGrupoPublicacion(Integer idGP, CGrupoDeInvestigacion idGrupoGP, CPublicacionBibliografica idPublicacionGP) {
        this.idGP = idGP;
        this.idGrupoGP = idGrupoGP;
        this.idPublicacionGP = idPublicacionGP;
    }

    public CuGrupoPublicacion() {
    }

    public CuGrupoPublicacion(Integer idGP) {
        this.idGP = idGP;
    }

    public Integer getIdGP() {
        return idGP;
    }

    public void setIdGP(Integer idGP) {
        this.idGP = idGP;
    }

    public CGrupoDeInvestigacion getIdGrupoGP() {
        return idGrupoGP;
    }

    public void setIdGrupoGP(CGrupoDeInvestigacion idGrupoGP) {
        this.idGrupoGP = idGrupoGP;
    }

    public CPublicacionBibliografica getIdPublicacionGP() {
        return idPublicacionGP;
    }

    public void setIdPublicacionGP(CPublicacionBibliografica idPublicacionGP) {
        this.idPublicacionGP = idPublicacionGP;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGP != null ? idGP.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoPublicacion)) {
            return false;
        }
        CuGrupoPublicacion other = (CuGrupoPublicacion) object;
        if ((this.idGP == null && other.idGP != null) || (this.idGP != null && !this.idGP.equals(other.idGP))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion[ idGP=" + idGP + " ]";
    }
    
}
