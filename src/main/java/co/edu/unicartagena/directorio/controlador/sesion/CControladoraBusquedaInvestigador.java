/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import javax.faces.bean.ViewScoped;
import javax.servlet.ServletContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraBusquedaInvestigador")
@ViewScoped
public class CControladoraBusquedaInvestigador extends CControladoraBusqueda implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;

    private FacesContext context = FacesContext.getCurrentInstance();

    private List<CUsuario> investigadores = null;
    private String linea;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.granArea = null;
        this.area = null;
        this.especilidad = null;
    }

    public CControladoraBusquedaInvestigador() {
        this.textoBusqueda = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("search");
        this.fac = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("fac");
        this.prog = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("prog");
        this.gArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("gArea");
        this.mArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("mArea");
        this.pEsp = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pEsp");
        this.linea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("linea");
    }

    public List<CUsuario> resultadosInvestigador() {
        List<CUsuario> investigadores = ejbFacadeUsuario.findAll();
        investigadores.remove(ejbFacadeUsuario.find("123456789"));

        List<CUsuario> resultados = new ArrayList<>();

        if ((this.pEsp != null) && (!this.pEsp.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioEspecialidadList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioEspecialidadList().get(j).getIdEspecialidadUE().getIdEspecialidad().equals(Integer.parseInt(this.pEsp))) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        } else {
            if ((this.mArea != null) && (!this.mArea.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < investigadores.size()) {
                    for (int j = 0; j < investigadores.get(i).getCuUsuarioEspecialidadList().size(); j++) {
                        if (investigadores.get(i).getCuUsuarioEspecialidadList().get(j).getIdEspecialidadUE().getIdArea().getIdArea().equals(Integer.parseInt(this.mArea))) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        investigadores.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            } else {
                if ((this.gArea != null) && (!this.gArea.equals(""))) {
                    boolean esta = false;
                    int i = 0;
                    while (i < investigadores.size()) {
                        for (int j = 0; j < investigadores.get(i).getCuUsuarioEspecialidadList().size(); j++) {
                            if (investigadores.get(i).getCuUsuarioEspecialidadList().get(j).getIdEspecialidadUE().getIdArea().getIdGranArea().getIdGranArea().equals(Integer.parseInt(this.gArea))) {
                                esta = true;
                            }
                        }
                        if (!esta) {
                            investigadores.remove(i);
                        } else {
                            i++;
                            esta = false;
                        }
                    }
                }
            }
        }

        if ((this.linea != null) && (!this.linea.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioLineaList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioLineaList().get(j).getIdLineaUL().getNombre().toUpperCase().contains(this.linea.toUpperCase())) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        }

        if ((this.prog != null) && (!this.prog.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioGiList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioGiList().get(j).getCodigoGI().getIdGrupoPrograma().getCodigo().equals(this.prog)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        } else {
            if ((this.fac != null) && (!this.fac.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < investigadores.size()) {
                    for (int j = 0; j < investigadores.get(i).getCuUsuarioGiList().size(); j++) {
                        if (investigadores.get(i).getCuUsuarioGiList().get(j).getCodigoGI().getIdGrupoPrograma().getCodFacultadP().getCodigo().equals(this.fac)) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        investigadores.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            }
        }

        if (this.textoBusqueda == null) {
            return investigadores;
        }
        String[] palabras = this.palabras();

        for (CUsuario resultado : investigadores) {
            if (palabras.length != 0) {
                for (String palabra : palabras) {
                    if (resultado.nombreCompleto().contains(palabra.toUpperCase())) {
                        resultados.add(resultado);
                        break;
                    }
                }
            } else {
                if (resultado.nombreCompleto().contains(textoBusqueda.toUpperCase())) {
                    resultados.add(resultado);
                }
            }
        }

        for (CUsuario investigadore : investigadores) {
            for (int j = 0; j < investigadore.getCuUsuarioGiList().size(); j++) {
                if ((investigadore.getCuUsuarioGiList().get(j).getCodigoGI().getNombre().toUpperCase().contains(textoBusqueda.toUpperCase())) && (!resultados.contains(investigadore))) {
                    resultados.add(investigadore);
                    break;
                }
            }
        }

        return resultados;
    }

    public void busquedaAvanzada() throws IOException {
        ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
        String realPath = servletContext.getContextPath();

        String direccion = realPath + "/resultadosBusquedaInvestigador.xhtml?";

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

        FacesContext.getCurrentInstance().getExternalContext().redirect(direccion);
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public List<CUsuario> getInvestigadores() {
        if (this.investigadores == null) {
            this.investigadores = this.resultadosInvestigador();
        }
        return investigadores;
    }

    public void setInvestigadores(List<CUsuario> investigadores) {
        this.investigadores = investigadores;
    }

}
