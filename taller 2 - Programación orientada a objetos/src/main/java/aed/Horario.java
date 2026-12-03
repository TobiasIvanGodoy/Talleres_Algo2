package aed;

public class Horario {
    private int horaH;
    private int minutosH;

    public Horario(int hora, int minutos) {
        horaH = hora;
        minutosH = minutos;
    }

    public int hora() {
        return horaH;
    }

    public int minutos() {
        return minutosH;
    }

    @Override
    public String toString() {
        return horaH + ":" + minutosH;
    }

    @Override
    public boolean equals(Object otro) {
        boolean esNull = (otro == null);
        if (esNull) {
            return false;
        }
        boolean esOtraClase = otro.getClass() != this.getClass();
        if (esOtraClase) {
            return false;
        }
        Horario otraHora = (Horario) otro;
        return ((otraHora.horaH == horaH) && (otraHora.minutosH == minutosH));
    }

}
