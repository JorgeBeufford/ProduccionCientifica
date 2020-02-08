/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.servlet.ServletContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraBusquedaGrupo")
@ViewScoped
public class CControladoraBusquedaGrupo extends CControladoraBusqueda implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade ejbFacadeGrupo;

    private FacesContext context = FacesContext.getCurrentInstance();

    private String linea;
    private String clas;
    private List<CGrupoDeInvestigacion> grupos = null;

    public CControladoraBusquedaGrupo() {
        this.textoBusqueda = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("search");
        this.fac = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("fac");
        this.prog = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("prog");
        this.linea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("linea");
        this.clas = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("clas");
    }

    public List<CGrupoDeInvestigacion> resultadosGrupos() {
        List<CGrupoDeInvestigacion> grupos = ejbFacadeGrupo.findAll();        
        List<CGrupoDeInvestigacion> resultados = new ArrayList<>();    
        
        if ((this.linea != null) && (!this.linea.equals(""))) {
            
            int i = 0;
            boolean esta = false;
            while (i < grupos.size()) {
                for (int j = 0; j < grupos.get(i).getCuGrupoLineaList().size(); j++) { 
                    if (grupos.get(i).getCuGrupoLineaList().get(j).getIdLineaGL().getNombre().toUpperCase().contains(this.linea.toUpperCase())) {                        
                        esta = true;                        
                    }
                }
                if (!esta) {
                    grupos.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        }

        if ((this.prog != null) && (!this.prog.equals(""))) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getIdGrupoPrograma().getCodigo().equals(this.prog)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        } else {
            if ((this.fac != null) && (!this.fac.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < grupos.size()) {                    
                        if (grupos.get(i).getIdGrupoPrograma().getCodFacultadP().getCodigo().equals(this.fac)) {
                            esta = true;
                        }                    
                    if (!esta) {
                        grupos.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            }
        }

        if ((this.clas != null) && (!this.clas.equals(""))) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getClasificacion().equalsIgnoreCase(this.clas)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        }
        
        if (this.textoBusqueda == null) {
            return grupos;
        }

        String[] palabras = this.palabras();
        
        for (CGrupoDeInvestigacion resultado : grupos) {
            if (palabras.length != 0) {
                for (String palabra : palabras) {
                    if (resultado.getNombre().toUpperCase().contains(palabra)) {
                        if (!resultados.contains(resultado)) {
                            resultados.add(resultado);
                        }
                        break;
                    }
                }
            } else if (resultado.getNombre().toUpperCase().contains(textoBusqueda)) {
                if (!resultados.contains(resultado)) {
                    resultados.add(resultado);
                }
            }
        }

        for (CGrupoDeInvestigacion resultado : grupos) {
            for (CuUsuarioGi integranteGrupo : resultado.getCuUsuarioGiList()) {
                if (palabras.length != 0) {
                    for (String palabra : palabras) {
                        if (integranteGrupo.getCodigoUsuario().nombreCompleto().contains(palabra)) {
                            if (!resultados.contains(resultado)) {
                                resultados.add(resultado);
                            }
                            break;
                        }
                    }
                } else if (integranteGrupo.getCodigoUsuario().nombreCompleto().contains(textoBusqueda)) {
                    if (!resultados.contains(resultado)) {
                        resultados.add(resultado);
                    }
                }
            }
        }

        return resultados;
    }

    public void busquedaAvanzada() throws IOException {
        ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
        String realPath = servletContext.getContextPath();
        String direccion = realPath + "/resultadosBusquedaGrupos.xhtml?";
        
        if ((this.textoBusqueda != null) && (!this.textoBusqueda.equals(""))) {
            direccion += "search=" + this.textoBusqueda;
        }
        if (this.especilidad != null) {
            direccion += "&pEsp=" + this.pEsp;
        } else if (this.area != null) {
            direccion += "&mArea=" + this.mArea;
        } else if (this.granArea != null) {
            direccion += "&gArea=" + this.gArea;
        }

        if (this.programa != null) {
            direccion += "&prog=" + this.prog;
        } else if (this.facultad != null) {
            direccion += "&fac=" + this.fac;
        }

        if ((this.linea != null) && (!this.linea.equals(""))) {
            direccion += "&linea=" + this.linea;
        }

        if ((this.clas != null) && (!this.clas.equals(""))) {
            direccion += "&clas=" + this.clas;
        }
        FacesContext.getCurrentInstance().getExternalContext().redirect(direccion);
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public String getClas() {
        return clas;
    }

    public void setClas(String clas) {
        this.clas = clas;
    }

    @Override
    public List<CGrupoDeInvestigacion> getGrupos() {
        if (this.grupos == null) {
            this.grupos = resultadosGrupos();
        }
        return grupos;
    }

    @Override
    public void setGrupos(List<CGrupoDeInvestigacion> grupos) {
        this.grupos = grupos;
    }

}
