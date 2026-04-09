/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.upse.contactos.controlador;

import static ec.edu.upse.contactos.general.BD.contactosBD;
import static ec.edu.upse.contactos.general.Mod_general.DIRVISTAS;
import static ec.edu.upse.contactos.general.Mod_general.detectarTecla;
import static ec.edu.upse.contactos.general.Mod_general.fun_mensajeError;
import static ec.edu.upse.contactos.general.Mod_general.fun_mensajeInformacion;
import ec.edu.upse.contactos.modelo.Contacto;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

/**
 * FXML Controller class
 *
 * @author Jaime
 */
public class ContactosController implements Initializable {

    @FXML
    private Button btn_cerrar;
    @FXML
    private Button btn_grabar;
    @FXML
    private TextField txt_cedula;
    @FXML
    private TextField txt_nombres;
    @FXML
    private TextArea txt_direccion;
    @FXML
    private CheckBox chk_validar;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        detectarTecla(txt_cedula,KeyCode.ENTER,txt_nombres);
        detectarTecla(txt_nombres,KeyCode.ENTER,txt_direccion);
        detectarTecla(txt_direccion,KeyCode.ENTER,btn_grabar);
    }

    @FXML
    private void acc_cerrar(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS + "principal");
    }

    @FXML
    private void acc_grabar(ActionEvent event) {
        try {
            if (fun_validar()) {
                String cedula = this.txt_cedula.getText();
                String nombres = this.txt_nombres.getText();
                String direccion = this.txt_direccion.getText();
                Contacto objContacto = new Contacto(cedula, nombres, direccion);
                contactosBD.add(objContacto);
                fun_mensajeInformacion("Se registró con Exito ");
                //falta limpiar la pantalla
                fun_limpiarPantalla();
                //colocar el cursor en txt_cedula
                this.txt_cedula.requestFocus();

                for (Contacto contacto : contactosBD) {
                    System.out.println("CEDULA: " + contacto.getCedula());
                }
            }
        } catch (Exception e) {
        }
    }

    private boolean fun_validar() {
        /*
        NOMBRE DE LA FUNCIÓN:fun_validar
        DESCRIPCIÓN:VALÍDA QUE LOS CAMPOS DE INGRESO NO SEAN VACIOS, RETORNA FALSO SI NO CUMPLE
        AUTOR: JAIME OROZCO
        FECHA DE CREACIÓN:04/08/2025
        AUTOR MODIFICA: JAIME OROZCO
        MOTIVO: se agrego un nuevo campo la dirección
        FECHA DE MODIFICACIÓN:06/04/2026
         */
        try {
            if (this.txt_cedula.getText().trim().isEmpty()) {
                fun_mensajeInformacion("Registre la cédula");
                this.txt_cedula.requestFocus();
                this.chk_validar.setSelected(false);
                return false;
            }
            
            if (!validarCedulaEcuatoriana(this.txt_cedula.getText().trim())) {
                fun_mensajeInformacion("La cédula ingresada no es válida o no corresponde a Ecuador");
                this.txt_cedula.requestFocus();
                this.chk_validar.setSelected(false);
                return false;
            }
            
            if (this.txt_nombres.getText().trim().isEmpty()) {
                fun_mensajeInformacion("Registre los nombres");
                this.txt_nombres.requestFocus();
                this.chk_validar.setSelected(false);
                return false;
            }
            if (this.txt_direccion.getText().trim().isEmpty()) {
                fun_mensajeInformacion("Registre la dirección");
                this.txt_direccion.requestFocus();
                this.chk_validar.setSelected(false);
                return false;
            }

            // Si todas las validaciones pasan, se marca el checkbox indicando datos completos y correctos
            this.chk_validar.setSelected(true);
            return true;
        } catch (Exception e) {
            this.chk_validar.setSelected(false);
            return false;
        }
    }

    /**
     * Valida que una cadena sea una cédula ecuatoriana válida mediante el algoritmo de Módulo 10.
     */
    private boolean validarCedulaEcuatoriana(String cedula) {
        // Validar longitud y que solo contenga números
        if (cedula == null || cedula.length() != 10 || !cedula.matches("\\d+")) {
            return false;
        }
        
        try {
            // Los dos primeros dígitos corresponden a la provincia (01 - 24) o 30 para ecuatorianos en el exterior
            int provincia = Integer.parseInt(cedula.substring(0, 2));
            if ((provincia < 1 || provincia > 24) && provincia != 30) {
                return false;
            }
            
            // El tercer dígito es menor a 6 para personas naturales (cédulas de identidad)
            int tercerDigito = Integer.parseInt(cedula.substring(2, 3));
            if (tercerDigito >= 6) {
                return false;
            }
            
            // Algoritmo Módulo 10
            int suma = 0;
            for (int i = 0; i < 9; i++) {
                int digito = Character.getNumericValue(cedula.charAt(i));
                if (i % 2 == 0) { // Posiciones impares (índices 0, 2, 4, 6, 8)
                    digito *= 2;
                    if (digito > 9) {
                        digito -= 9;
                    }
                }
                suma += digito;
            }
            
            // Se resta la suma a la decena superior más cercana
            int digitoVerificadorCalculado = (suma % 10 != 0) ? 10 - (suma % 10) : 0;
            int digitoVerificadorReal = Character.getNumericValue(cedula.charAt(9));
            
            return digitoVerificadorCalculado == digitoVerificadorReal;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void fun_limpiarPantalla() {
        try {
            this.txt_cedula.clear();
            this.txt_nombres.clear();
            this.txt_direccion.clear();
            this.chk_validar.setSelected(false);
        } catch (Exception e) {
            fun_mensajeError(e.getMessage());
        }
    }
}//fin clase
