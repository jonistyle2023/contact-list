/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.upse.contactos.controlador;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import ec.edu.upse.contactos.modelo.Contacto;
import ec.edu.upse.contactos.modelo.Telefono;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import static ec.edu.upse.contactos.general.BD.contactosBD;
import static ec.edu.upse.contactos.general.Mod_general.*;

/**
 * FXML Controller class
 *
 * @author Jonat
 */
public class TelefonosController implements Initializable {

    @FXML
    private Button btn_cerrar;
    @FXML
    private ComboBox<Contacto> cbo_contactos;
    @FXML
    private TextField txt_numero;
    @FXML
    private Button btn_grabar;
    @FXML
    private TextField txt_operadoras;


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.cargarContactos();
        } catch (Exception e) {

        }
    }

    @FXML
    private void acc_irCerrar(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS+"principal");
    }

    @FXML
    private void acc_irGrabar(ActionEvent event) {
        try {
            if(fun_validar()){
                Telefono objTelefono=new Telefono(
                        this.txt_operadoras.getText(),
                        this.txt_numero.getText()
                );
                this.cbo_contactos.getSelectionModel().getSelectedItem().addTelefonos(objTelefono);
                fun_mensajeInformacion("Se registró con éxito");
                fun_limpiar();
            }
        } catch (Exception e) {
        }
    }

    public void cargarContactos(){
        try {
            this.cbo_contactos.getItems().addAll(contactosBD);
        } catch (Exception e) {
            fun_mensajeError(e.getMessage());
        }
    }

    // Función para seleccionar un solo contacto y validar la operadora
    private boolean fun_validar(){
        try {
            // Validar que se seleccione un contacto
            if (this.cbo_contactos.getSelectionModel().getSelectedItem() == null) {
                fun_mensajeInformacion("Seleccione un contacto");
                this.cbo_contactos.requestFocus();
                return false;
            }

            // Validar operadora vacía
            if (this.txt_operadoras.getText().trim().isEmpty()) {
                fun_mensajeInformacion("Ingrese la operadora");
                this.txt_operadoras.requestFocus();
                return false;
            }

            // Validar operadora correcta
            String operadora = this.txt_operadoras.getText().trim().toLowerCase();
            if (!(operadora.equals("claro") ||
                    operadora.equals("movistar") ||
                    operadora.equals("cnt") ||
                    operadora.equals("tuenti"))) {

                fun_mensajeInformacion("Operadora no válida (Claro, Movistar, CNT, Tuenti)");
                this.txt_operadoras.requestFocus();
                return false;
            }

            // Validar número vacío
            if (this.txt_numero.getText().trim().isEmpty()) {
                fun_mensajeInformacion("Ingrese el número de teléfono");
                this.txt_numero.requestFocus();
                return false;
            }

            // Validar número ecuatoriano (10 dígitos y empieza con 09)
            if (!this.txt_numero.getText().trim().matches("^09\\d{8}$")) {
                fun_mensajeInformacion("Número inválido (debe tener 10 dígitos y empezar con 09)");
                this.txt_numero.requestFocus();
                return false;
            }

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    private void fun_limpiar(){
        this.txt_operadoras.clear();
        this.txt_numero.clear();
        this.txt_operadoras.requestFocus();
    }

}//fin clase
