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
@Table(name = "tu_grupo_ia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CuGrupoIa.findAll", query = "SELECT c FROM CuGrupoIa c"),
    @NamedQuery(name = "CuGrupoIa.findByIdGIA", query = "SELECT c FROM CuGrupoIa c WHERE c.idGIA = :idGIA")})
public class CuGrupoIa implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "Id_GIA")
    private Integer idGIA;
    @JoinColumn(name = "Id_GrupoGIA", referencedColumnName = "Codigo")
    @ManyToOne(optional = false)
    private CGrupoDeInvestigacion idGrupoGIA;
    @JoinColumn(name = "Id_InvestigacionGIA", referencedColumnName = "Id_IA")
    @ManyToOne(optional = false)
    private CInvestigacionAnimal idInvestigacionGIA;

    public CuGrupoIa() {
    }

    public CuGrupoIa(Integer idGIA, CGrupoDeInvestigacion idGrupoGIA, CInvestigacionAnimal idInvestigacionGIA) {
        this.idGIA = idGIA;
        this.idGrupoGIA = idGrupoGIA;
        this.idInvestigacionGIA = idInvestigacionGIA;
    }

    public CuGrupoIa(Integer idGIA) {
        this.idGIA = idGIA;
    }

    public Integer getIdGIA() {
        return idGIA;
    }

    public void setIdGIA(Integer idGIA) {
        this.idGIA = idGIA;
    }

    public CGrupoDeInvestigacion getIdGrupoGIA() {
        return idGrupoGIA;
    }

    public void setIdGrupoGIA(CGrupoDeInvestigacion idGrupoGIA) {
        this.idGrupoGIA = idGrupoGIA;
    }

    public CInvestigacionAnimal getIdInvestigacionGIA() {
        return idInvestigacionGIA;
    }

    public void setIdInvestigacionGIA(CInvestigacionAnimal idInvestigacionGIA) {
        this.idInvestigacionGIA = idInvestigacionGIA;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGIA != null ? idGIA.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuGrupoIa)) {
            return false;
        }
        CuGrupoIa other = (CuGrupoIa) object;
        if ((this.idGIA == null && other.idGIA != null) || (this.idGIA != null && !this.idGIA.equals(other.idGIA))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.unicartagena.directorio.modelo.logica.CuGrupoIa[ idGIA=" + idGIA + " ]";
    }
    
}
