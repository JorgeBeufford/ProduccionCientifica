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
@Table(name = "tu_grupo_linea")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoLinea.findAll", query = "SELECT c FROM CuGrupoLinea c"),
    @NamedQuery(name = "CuGrupoLinea.findByIdGL", query = "SELECT c FROM CuGrupoLinea c WHERE c.idGL = :idGL")})
public class CuGrupoLinea implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GL")
    private Integer idGL;
    @JoinColumn(name = "CodigoGL", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion codigoGL;
    @JoinColumn(name = "Id_LineaGL", referencedColumnName = "Id_Linea")
    @ManyToOne(optional = false)
    private CLinea idLineaGL;

    public CuGrupoLinea() {
    }

    public CuGrupoLinea(Integer idGL) {
        this.idGL = idGL;
    }

    public Integer getIdGL() {
        return idGL;
    }

    public void setIdGL(Integer idGL) {
        this.idGL = idGL;
    }

    public CGrupoDeInvestigacion getCodigoGL() {
        return codigoGL;
    }

    public void setCodigoGL(CGrupoDeInvestigacion codigoGL) {
        this.codigoGL = codigoGL;
    }

    public CLinea getIdLineaGL() {
        return idLineaGL;
    }

    public void setIdLineaGL(CLinea idLineaGL) {
        this.idLineaGL = idLineaGL;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGL != null ? idGL.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoLinea)) {
            return false;
        }
        CuGrupoLinea other = (CuGrupoLinea) object;
        if ((this.idGL == null && other.idGL != null) || (this.idGL != null && !this.idGL.equals(other.idGL))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea[ idGL=" + idGL + " ]";
    }
    
}
