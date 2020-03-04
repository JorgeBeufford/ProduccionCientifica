/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CInvestigacionAnimal;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoIa;
import co.edu.unicartagena.directorio.modelo.logica.CuIaEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIa;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorPoblacionMejorada")
@SessionScoped
public class ControladorPoblacionMejorada extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CInvestigacionAnimalFacade ejbFacadeIA;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoIaFacade ejbFacadeGrupoIA;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioIaFacade ejbFacadeUsuarioIA;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuIaEspecialidadFacade ejbFacadeEspecialidadIA;

    private List<CuUsuarioIa> items = null;
    private CuUsuarioIa selected;
    private CInvestigacionAnimal poblacionMejorada;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> coautores;
    private String coautoresExternos;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.poblacionMejorada = new CInvestigacionAnimal();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }

    public void crear() {
        int idIA;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        poblacionMejorada.setTipoIA("Población Mejorada");

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
        
        if ((this.poblacionMejorada.getCoautoresExt() != null) && (!this.poblacionMejorada.getCoautoresExt().equals(""))) {
            Coautores += ", " + poblacionMejorada.getCoautoresExt();
        }
        
        poblacionMejorada.setCoautores(Coautores);

        this.ejbFacadeIA.create(new CInvestigacionAnimal(idIA = ejbFacadeIA.maximoValor() + 1, poblacionMejorada));
        this.poblacionMejorada.setIdIA(idIA);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioIA.create(new CuUsuarioIa(this.ejbFacadeUsuarioIA.maximoValor() + 1, coautore, poblacionMejorada));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadeEspecialidadIA.create(new CuIaEspecialidad(ejbFacadeEspecialidadIA.maximoValor() + 1, especiales, poblacionMejorada));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoIA.create(new CuGrupoIa(this.ejbFacadeGrupoIA.maximoValor() + 1, grupo, poblacionMejorada));
        }

        this.poblacionMejorada = new CInvestigacionAnimal();
        this.especialidades = new ArrayList<>();
        this.coautores = new ArrayList<>();
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Población Mejorada Registrada", "Población Mejorada Registrada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacadeIA.edit(this.selected.getIdInvestigacionUIA());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Población Mejorada actualizada", "Población Mejorada actualizada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        try {
            this.ejbFacadeUsuarioIA.remove(selected);
            
            CInvestigacionAnimal producto = this.ejbFacadeIA.find(this.selected.getIdInvestigacionUIA().getIdIA());
            
            List<CuUsuarioIa> usuariosIA = this.ejbFacadeUsuarioIA.usuariosInvestigacionAnimal(producto.getIdIA());
            if (!usuariosIA.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuariosIA.size(); i++) {
                    NuevosCoautores += usuariosIA.get(i).getIdUsuarioUIA().getNombreCitaciones();
                    if (i != usuariosIA.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadeIA.edit(producto);
            } else {
                
                for (CuIaEspecialidad cuIaEspecialidadList : this.ejbFacadeEspecialidadIA.especialidadesIA(producto.getIdIA())) {
                    this.ejbFacadeEspecialidadIA.remove(cuIaEspecialidadList);
                }
                
                for (CuGrupoIa cuGrupoIaList : this.ejbFacadeGrupoIA.gruposIA(producto.getIdIA())) {
                    this.ejbFacadeGrupoIA.remove(cuGrupoIaList);
                }
                this.ejbFacadeIA.remove(producto);
            }
            
            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Población Mejorada eliminada", "Población Mejorada eliminada");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar producto", "No es posible eliminar producto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public List<CuUsuarioIa> getItems() {
        if (this.items == null) {
            items = this.ejbFacadeUsuarioIA.investigacionesAnimalUsuario(this.usuario.getCodigo());
            int i = 0;
            while (i < items.size()) {
                if (!items.get(i).getIdInvestigacionUIA().getTipoIA().equals("Población Mejorada")) {
                    items.remove(i);
                } else {
                    i++;
                }
            }
        }
        return items;
    }

    public void setItems(List<CuUsuarioIa> items) {
        this.items = items;
    }

    public CuUsuarioIa getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioIa selected) {
        this.selected = selected;
    }
    
    public CInvestigacionAnimal getPoblacionMejorada() {
        return poblacionMejorada;
    }

    public void setPoblacionMejorada(CInvestigacionAnimal poblacionMejorada) {
        this.poblacionMejorada = poblacionMejorada;
    }
    
    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
    }

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }
}