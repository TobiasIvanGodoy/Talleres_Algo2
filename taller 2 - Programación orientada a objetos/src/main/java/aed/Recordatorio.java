package aed;

public class Recordatorio {
    private String mensajeR;
    private Fecha fechaR;
    private Horario horarioR;

    public Recordatorio(String mensaje, Fecha fecha, Horario horario) {
        mensajeR = mensaje;
        fechaR = new Fecha(fecha);
        horarioR = horario;
    }

    public Horario horario() {
        return horarioR;
    }

    public Fecha fecha() {
        Fecha f = new Fecha(fechaR);
        return f;
    }

    public String mensaje() {
        return mensajeR;
    }

    @Override
    public String toString() {
        return mensajeR + " @ " + fechaR + " " + horarioR;
    }

    @Override
    public boolean equals(Object otro) {
        boolean esnull = (otro == null);
        if (esnull) {
            return false;
        }
        boolean nomismoTipo = otro.getClass() != this.getClass();
        if (nomismoTipo) {
            return false;
        } 
        Recordatorio otroRecordatorio = (Recordatorio) otro;
        return ((mensajeR.equals(otroRecordatorio.mensajeR)) && (fechaR.equals(otroRecordatorio.fechaR)) && (horarioR.equals(otroRecordatorio.horarioR)));
    }

}
