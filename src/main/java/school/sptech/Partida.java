package school.sptech;

public class Partida {

    private Time mandante;
    private Time visitante;
    private Integer golsMandante;
    private Integer golsVisitante;
    private Integer rodada;

    public Partida(Time mandante, Time visitante, Integer golsMandante, Integer golsVisitante, Integer rodada) {
        this.mandante = mandante;
        this.visitante = visitante;
        this.golsMandante = golsMandante;
        this.golsVisitante = golsVisitante;
        this.rodada = rodada;
    }

    public Time getMandante() {
        return mandante;
    }

    public Time getVisitante() {
        return visitante;
    }

    public Integer getGolsMandante() {
        return golsMandante;
    }

    public Integer getGolsVisitante() {
        return golsVisitante;
    }

    public Integer getRodada() {
        return rodada;
    }

    @Override
    public String toString() {
        return mandante.getSigla() + " " + golsMandante + " x " + golsVisitante + " " + visitante.getSigla();
    }
}
