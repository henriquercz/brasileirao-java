package school.sptech;

public class LinhaTabela {

    private Time time;
    private Integer pontos;
    private Integer jogos;
    private Integer vitorias;
    private Integer empates;
    private Integer derrotas;
    private Integer golsPro;
    private Integer golsContra;

    public LinhaTabela(Time time) {
        this.time = time;
        this.pontos = 0;
        this.jogos = 0;
        this.vitorias = 0;
        this.empates = 0;
        this.derrotas = 0;
        this.golsPro = 0;
        this.golsContra = 0;
    }

    public void registrarPartida(Integer golsPro, Integer golsContra) {
        this.jogos++;
        this.golsPro += golsPro;
        this.golsContra += golsContra;

        if (golsPro > golsContra) {
            this.vitorias++;
            this.pontos += 3;
        } else if (golsPro == golsContra) {
            this.empates++;
            this.pontos += 1;
        } else {
            this.derrotas++;
        }
    }

    public Integer getSaldo() {
        return golsPro - golsContra;
    }

    public Time getTime() {
        return time;
    }

    public Integer getPontos() {
        return pontos;
    }

    public Integer getJogos() {
        return jogos;
    }

    public Integer getVitorias() {
        return vitorias;
    }

    public Integer getEmpates() {
        return empates;
    }

    public Integer getDerrotas() {
        return derrotas;
    }

    public Integer getGolsPro() {
        return golsPro;
    }

    public Integer getGolsContra() {
        return golsContra;
    }
}
