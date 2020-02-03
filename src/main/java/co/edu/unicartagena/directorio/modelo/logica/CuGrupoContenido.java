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
@Table(name = "tu_grupo_contenido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoContenido.findAll", query = "SELECT c FROM CuGrupoContenido c"),
    @NamedQuery(name = "CuGrupoContenido.findByIdGC", query = "SELECT c FROM CuGrupoContenido c WHERE c.idGC = :idGC")})
public class CuGrupoContenido implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GC")
    private Integer idGC;
    @JoinColumn(name = "Id_Grupo_GC", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoGC;
    @JoinColumn(name = "Id_Contenido_GC", referencedColumnName = "Id_Contenido")
    @ManyToOne(optional = false)
    private CContenido idContenidoGC;

    public CuGrupoContenido() {
    }

    public CuGrupoContenido(Integer idGC, CGrupoDeInvestigacion idGrupoGC, CContenido idContenidoGC) {
        this.idGC = idGC;
        this.idGrupoGC = idGrupoGC;
        this.idContenidoGC = idContenidoGC;
    }

    public CuGrupoContenido(Integer idGC) {
        this.idGC = idGC;
    }

    public Integer getIdGC() {
        return idGC;
    }

    public void setIdGC(Integer idGC) {
        this.idGC = idGC;
    }

    public CGrupoDeInvestigacion getIdGrupoGC() {
        return idGrupoGC;
    }

    public void setIdGrupoGC(CGrupoDeInvestigacion idGrupoGC) {
        this.idGrupoGC = idGrupoGC;
    }

    public CContenido getIdContenidoGC() {
        return idContenidoGC;
    }

    public void setIdContenidoGC(CContenido idContenidoGC) {
        this.idContenidoGC = idContenidoGC;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGC != null ? idGC.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoContenido)) {
            return false;
        }
        CuGrupoContenido other = (CuGrupoContenido) object;
        if ((this.idGC == null && other.idGC != null) || (this.idGC != null && !this.idGC.equals(other.idGC))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoContenido[ idGC=" + idGC + " ]";
    }
    
}
