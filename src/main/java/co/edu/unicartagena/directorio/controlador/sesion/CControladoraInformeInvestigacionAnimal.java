/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CInvestigacionAnimal;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.Visibility;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraInformeInvestigacionAnimal")
@SessionScoped
public class CControladoraInformeInvestigacionAnimal implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CInvestigacionAnimalFacade ejbFacade;
    private List<CInvestigacionAnimal> items = null;
    private List<CInvestigacionAnimal> variedadesVegetal = null;
    private List<CInvestigacionAnimal> razasAnimal = null;
    private List<CInvestigacionAnimal> poblacionesMejorada = null;
    private List<Boolean> list;
    
    @PostConstruct
    public void init() {
        list = Arrays.asList(true, true, true, true, true, true, true, true);
    }
    
    public void onToggle(ToggleEvent e) {
        list.set((Integer) e.getData(), e.getVisibility() == Visibility.VISIBLE);
    }

    public List<CInvestigacionAnimal> getItems() {
        if (items == null) {
            items = ejbFacade.findAll();
        }
        return items;
    }

    public void setItems(List<CInvestigacionAnimal> items) {
        this.items = items;
    }

    public List<CInvestigacionAnimal> getVariedadesVegetal() {
        if (variedadesVegetal == null) {
            variedadesVegetal = new ArrayList<>();
            for (CInvestigacionAnimal variedad : this.getItems()) {
                if (variedad.getTipoIA().equals("Variedad Vegetal")) {
                    variedadesVegetal.add(variedad);
                }
            }
        }
        return variedadesVegetal;
    }

    public void setVariedadesVegetal(List<CInvestigacionAnimal> variedadesVegetal) {
        this.variedadesVegetal = variedadesVegetal;
    }

    public List<CInvestigacionAnimal> getRazasAnimal() {
        if (razasAnimal == null) {
            razasAnimal = new ArrayList<>();
            for (CInvestigacionAnimal raza : this.getItems()) {
                if (raza.getTipoIA().equals("Nueva Raza Animal")) {
                    razasAnimal.add(raza);
                }
            }
        }
        return razasAnimal;
    }

    public void setRazasAnimal(List<CInvestigacionAnimal> razasAnimal) {
        this.razasAnimal = razasAnimal;
    }

    public List<CInvestigacionAnimal> getPoblacionesMejorada() {
        if (poblacionesMejorada == null) {
            poblacionesMejorada = new ArrayList<>();
            for (CInvestigacionAnimal poblacion : this.getItems()) {
                if (poblacion.getTipoIA().equals("Población Mejorada")) {
                    poblacionesMejorada.add(poblacion);
                }
            }
        }
        return poblacionesMejorada;
    }

    public void setPoblacionesMejorada(List<CInvestigacionAnimal> poblacionesMejorada) {
        this.poblacionesMejorada = poblacionesMejorada;
    }     

    public List<Boolean> getList() {
        return list;
    }

    public void setList(List<Boolean> list) {
        this.list = list;
    }
    
}
