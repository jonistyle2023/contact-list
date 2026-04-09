/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.upse.contactos.controlador;

import static ec.edu.upse.contactos.general.BD.contactosBD;
import static ec.edu.upse.contactos.general.Mod_general.DIRVISTAS;
import ec.edu.upse.contactos.modelo.Contacto;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author jonat
 */
public class ListacontactosController implements Initializable {

    @FXML
    private Button btn_cerrar;
    @FXML
    private TableView<Contacto> tbl_contactos;
    @FXML
    private TableColumn<?, ?> col_cedula;
    @FXML
    private TableColumn<?, ?> col_nombres;
    @FXML
    private TableColumn<?, ?> col_direccion;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        this.col_cedula.setCellValueFactory(new PropertyValueFactory("cedula"));
        this.col_nombres.setCellValueFactory(new PropertyValueFactory("nombres"));
        this.col_direccion.setCellValueFactory(new PropertyValueFactory("direccion"));
        fun_cargarContactos();
    }    

    @FXML
    private void acc_irCerrar(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS+"principal");
    }
    
    private void fun_cargarContactos(){
        try {
            this.tbl_contactos.getItems().clear();//LIMPIAR TABLA
            this.tbl_contactos.getItems().addAll(contactosBD);
            
        } catch (Exception e) {
        }
    }
    
}//fin clase
