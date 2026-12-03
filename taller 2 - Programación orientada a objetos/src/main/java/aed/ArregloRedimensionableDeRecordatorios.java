package aed;

class ArregloRedimensionableDeRecordatorios {

    private Recordatorio[] arregloRecordatorios;

    public ArregloRedimensionableDeRecordatorios() {
        arregloRecordatorios = new Recordatorio[0];
    }

    public int longitud() {
        return arregloRecordatorios.length;
    }

    public void agregarAtras(Recordatorio i) {
        Recordatorio[] nuevo = new Recordatorio[arregloRecordatorios.length + 1];
        for(int j = 0; j < arregloRecordatorios.length; j++) {
            nuevo[j] = arregloRecordatorios[j];
        }
        nuevo[arregloRecordatorios.length] = i;
        arregloRecordatorios = nuevo;
    }

    public Recordatorio obtener(int i) {
        return arregloRecordatorios[i];
    }

    public void quitarAtras() {
        if (arregloRecordatorios.length > 0) {
            Recordatorio[] nuevo = new Recordatorio[arregloRecordatorios.length - 1];
            for(int i = 0; i < nuevo.length; i++) {
                nuevo[i] = arregloRecordatorios[i];
            }
            arregloRecordatorios = nuevo;
        }
    }

    public void modificarPosicion(int indice, Recordatorio valor) {
        for(int i = 0; i < arregloRecordatorios.length; i++) {
            if (i == indice) {
                arregloRecordatorios[i] = valor;
            }
        }
    }

    public ArregloRedimensionableDeRecordatorios(ArregloRedimensionableDeRecordatorios vector) {
        arregloRecordatorios = new Recordatorio[vector.arregloRecordatorios.length];
        Recordatorio[] recordatorios = new Recordatorio[arregloRecordatorios.length];
        for( int i = 0; i < arregloRecordatorios.length; i++) {
            recordatorios[i] = vector.arregloRecordatorios[i];
        } 
        arregloRecordatorios = recordatorios;
    }

    public ArregloRedimensionableDeRecordatorios copiar() {
        ArregloRedimensionableDeRecordatorios nuevo = new ArregloRedimensionableDeRecordatorios();
        nuevo.arregloRecordatorios = new Recordatorio[arregloRecordatorios.length];
        for( int i = 0; i < arregloRecordatorios.length; i++) {
            nuevo.arregloRecordatorios[i] = arregloRecordatorios[i];
        }
        return nuevo;
    }
}
