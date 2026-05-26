package ec.edu.poo;

//Clase Servidor que hereda los atributos (extends) de la clase Activo Digital//
public class Servidor extends ActivoDigital {


    private String sistemaOperativo;

    //Constructor de la clase Servidor//
    public Servidor(String codigo, String nombre, int nivelRiesgo, boolean parcheAplicado, String sistemaOperativo) {
        //Invocacion del constructor de la clase padre ActivoDigital (super)//
        super(codigo, nombre, nivelRiesgo, parcheAplicado);
        this.sistemaOperativo = sistemaOperativo;
    }

    //Getter y Setter de sistemaOperativo//
    public String getSistemaOperativo() {
        return this.sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo =sistemaOperativo;
    }
}
