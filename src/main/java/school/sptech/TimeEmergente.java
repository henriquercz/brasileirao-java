package school.sptech;

public class TimeEmergente extends Time {

    private Integer anosSerieA;

    public TimeEmergente(String nome, String sigla, String cidade, Integer forca, Integer anosSerieA) {
        super(nome, sigla, cidade, forca);

        if (anosSerieA == null || anosSerieA < 0) {
            throw new DadosInvalidosException("Os anos na Série A não podem ser negativos.");
        }

        this.anosSerieA = anosSerieA;
    }

    @Override
    public Integer getForcaFinal() {
        Integer bonus = anosSerieA;

        if (bonus > 3) {
            bonus = 3;
        }

        return getForca() + bonus;
    }

    public Integer getAnosSerieA() {
        return anosSerieA;
    }

    public void setAnosSerieA(Integer anosSerieA) {
        this.anosSerieA = anosSerieA;
    }

    @Override
    public String toString() {
        return super.toString() + " | Anos na Série A: " + anosSerieA + " | Força final: " + getForcaFinal();
    }
}
