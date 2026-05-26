package ec.edu.poo;

import java.util.ArrayList;

public class GestorActivos {

    // Creacion del ArrayList para guardar objetos Activo Digital//
    private ArrayList<ActivoDigital> activos;

    //Constructor de Gestor de Activos//
    public GestorActivos() {
        //Crea un ArrayList vacio para ocupar //
        this.activos = new ArrayList<>();
    }

    //Metodo para limpiar la lista de activos agregados//
    public void reiniciar() {
        this.activos.clear();
    }

    // Metodo para registrar un activo con validacion de que no este repetido//
    public boolean registrarActivo(ActivoDigital activo) {
        if (activo == null || activo.getCodigo()== null){
            return false;
        }

        if (buscarPorCodigo(activo.getCodigo())!=null){
            return false;
        }
        return this.activos.add(activo);
    }

    //Metodo para buscar secuencialmente un activo mediante su codigo//
    public ActivoDigital buscarPorCodigo(String codigo) {
        if (codigo== null){
        return null;
    }
        for (ActivoDigital activo : this.activos){
            if (codigo.equals(activo.getCodigo())){
                return activo;
            }
        }
        return null;
    }


    //Metodo para contar cuantos activos superan el limite critico de peligro//
    public int contarActivosCriticos() {
        int contador= 0;
        for (ActivoDigital activo : this.activos){
            if (activo.getNivelRiesgo()>= 8){
                contador++;
            }
        }
        return contador;
    }


    //Metodo para calcular el promedio matematico del nivel del riesgo//
    public double calcularPromedioRiesgo() {
        if (this.activos.isEmpty()){
            return 0.0;
        }
        double sumaRiesgo =0;
        for (ActivoDigital activo : this.activos){
            sumaRiesgo += activo.getNivelRiesgo();
        }
        return sumaRiesgo/ this.activos.size();
    }


    //Metodo para buscar un activo especifico y mitiga su riesgo cambiando el estado del parche//
    public boolean aplicarParcheActivo(String codigo) {
        ActivoDigital activo = buscarPorCodigo(codigo);
        if (activo != null){
            activo.setParcheAplicado(true);
            return true;
        }
        return false;
    }


    //Metodo para retornar el tamaño del ArrayList//
    public int obtenerCantidadActivos() {
        return this.activos.size();
    }

    //Metodo para poder extraer y utlizar la lista completa//
    public ArrayList<ActivoDigital> obtenerActivos() {
        return activos;
    }
}
