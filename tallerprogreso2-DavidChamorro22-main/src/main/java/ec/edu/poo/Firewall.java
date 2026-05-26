package ec.edu.poo;

//Clase Firewall que hereda los atributos (extends) de la clase Activo Digital//
public class Firewall extends ActivoDigital {

    private int reglasActivas;

    //Constructor de la clase Firewall//
    public Firewall(String codigo, String nombre, int nivelRiesgo, boolean parcheAplicado, int reglasActivas) {
        //Invocacion del constructor de la clase padre ActivoDigital (super)//
        super(codigo, nombre, nivelRiesgo, parcheAplicado);
        this.reglasActivas = reglasActivas;
    }

    //Getter y Setter de sistemaOperativo//
    public int getReglasActivas() {
        return this.reglasActivas;
    }

    public void setReglasActivas(int reglasActivas) {
        this.reglasActivas = reglasActivas;
    }
}
