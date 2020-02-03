/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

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
        this.gArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("gArea");
        this.mArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("mArea");
        this.pEsp = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pEsp");
        this.linea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("linea");
        this.clas = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("clas");
    }

    public List<CGrupoDeInvestigacion> resultadosGrupos() {
        List<CGrupoDeInvestigacion> grupos = ejbFacadeGrupo.findAll();
        if (this.textoBusqueda == null) {
            return grupos;
        }
        List<CGrupoDeInvestigacion> resultados = new ArrayList<>();
        String[] palabras = this.palabras();
        if ((this.linea != null) && (!this.linea.equals(""))) {
            int i = 0;
            boolean esta = false;
            while (i < grupos.size()) {
                for (int j = 0; j < grupos.get(i).getCuGrupoLineaList().size(); j++) {
                    if (grupos.get(i).getCuGrupoLineaList().get(j).getIdLineaGL().getNombre().equals(this.linea)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    grupos.remove(i);
                } else {
                    i++;
                }
            }
        }

        if (this.programa != null) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getIdGrupoPrograma().equals(this.programa)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        }

        if ((this.clas != null) && (this.clas.equals(""))) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getClasificacion().equals(this.clas)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        }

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
        String direccion = "/Directorio/faces/resultadosBusquedaGrupos.xhtml?search=" + textoBusqueda;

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

        if (this.linea != null) {
            direccion += "&linea=" + this.linea;
        }

        if (this.clas != null) {
            direccion += "&clas" + this.clas;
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
