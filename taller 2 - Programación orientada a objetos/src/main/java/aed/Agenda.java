package aed;

public class Agenda {
    private Fecha fechaAgendada;
    private ArregloRedimensionableDeRecordatorios recordatoriosAgendados;

    public Agenda(Fecha fechaActual) {
        fechaAgendada = fechaActual;
        recordatoriosAgendados = new ArregloRedimensionableDeRecordatorios();
    }

    public void agregarRecordatorio(Recordatorio recordatorio) {
        recordatoriosAgendados.agregarAtras(recordatorio);
    }

    @Override
    public String toString() {
        String agendita = fechaAgendada + "\n=====\n";
        for(int i = 0; i < recordatoriosAgendados.longitud(); i++) {
            if (fechaActual().equals(recordatoriosAgendados.obtener(i).fecha())) {
                agendita += (recordatoriosAgendados.obtener(i) + "\n");
            }
        }
        return agendita;
    }

    public void incrementarDia() {
        fechaAgendada.incrementarDia();
    }

    public Fecha fechaActual() {
        Fecha fechin = new Fecha(fechaAgendada);
        return fechin;
    }

}
