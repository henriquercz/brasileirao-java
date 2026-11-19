package school.sptech;

public class TimeTradicional extends Time {

    private Integer qtdTitulos;

    public TimeTradicional(String nome, String sigla, String cidade, Integer forca, Integer qtdTitulos) {
        super(nome, sigla, cidade, forca);

        if (qtdTitulos == null || qtdTitulos < 0) {
            throw new DadosInvalidosException("A quantidade de títulos não pode ser negativa.");
        }

        this.qtdTitulos = qtdTitulos;
    }

    @Override
    public Integer getForcaFinal() {
        Integer bonus = qtdTitulos;

        if (bonus > 5) {
            bonus = 5;
        }

        return getForca() + bonus;
    }

    public Integer getQtdTitulos() {
        return qtdTitulos;
    }

    public void setQtdTitulos(Integer qtdTitulos) {
        this.qtdTitulos = qtdTitulos;
    }

    @Override
    public String toString() {
        return super.toString() + " | Títulos: " + qtdTitulos + " | Força final: " + getForcaFinal();
    }
}
