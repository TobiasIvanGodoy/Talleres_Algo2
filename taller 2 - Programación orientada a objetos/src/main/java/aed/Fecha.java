package aed;

public class Fecha {
    private int diaF;
    private int mesF;
    public Fecha(int dia, int mes) {
        diaF = dia;
        mesF = mes;
    }

    public Fecha(Fecha fecha) {
        diaF = fecha.dia();
        mesF = fecha.mes();
    }

    public Integer dia() {
        return diaF;
    }

    public Integer mes() {
        return mesF;
    }

    public String toString() {
        return diaF + "/" + mesF;
    }

    @Override
    public boolean equals(Object otra) {
        boolean esNull = (otra == null);
        if (esNull) {
            return false;
        }
        boolean claseDistinta = otra.getClass() !=  this.getClass();
        if (claseDistinta) {
            return false;
        }
        Fecha otraFecha = (Fecha) otra;

        return ((otraFecha.diaF == diaF) && (otraFecha.mesF == mesF));
    }   

    public void incrementarDia() {
        boolean diaValido = ((diaF + 1) <= diasEnMes(mesF));
        if (diaValido) {
            diaF += 1;
        } else {
            diaF = 1;
            if (mesF == 12) {
                mesF = 1;
            } else {
                mesF += 1;
            }
        }
    }

    private int diasEnMes(int mes) {
        int dias[] = {
                // ene, feb, mar, abr, may, jun
                31, 28, 31, 30, 31, 30,
                // jul, ago, sep, oct, nov, dic
                31, 31, 30, 31, 30, 31
        };
        return dias[mes - 1];
    }

}
