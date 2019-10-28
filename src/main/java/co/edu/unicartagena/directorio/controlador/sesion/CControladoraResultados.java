/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import java.io.Serializable;
import java.util.List;
import javax.inject.Named;
import javax.faces.view.ViewScoped;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraResultados")
@ViewScoped
public class CControladoraResultados implements Serializable {

    private List<CUsuario> resultados;
    private String textoBusqueda;
    public CControladoraResultados() {
    }

    public List<CUsuario> getResultados() {
        return resultados;
    }

    public void setResultados(List<CUsuario> resultados) {
        this.resultados = resultados;
    }

    public String getTextoBusqueda() {
        return textoBusqueda;
    }

    public void setTextoBusqueda(String textoBusqueda) {
        this.textoBusqueda = textoBusqueda;
    }
    
    
}
