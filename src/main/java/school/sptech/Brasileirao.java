package school.sptech;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Brasileirao {

    private List<Time> times;
    private List<Partida> partidas;
    private Integer rodadaAtual;
    private Random random;

    public Brasileirao() {
        this.times = new ArrayList<>();
        this.partidas = new ArrayList<>();
        this.rodadaAtual = 0;
        this.random = new Random();
    }

    public void adicionarTime(Time time) {
        times.add(time);
    }

    public List<Partida> simularRodada() {
        List<Partida> rodada = new ArrayList<>();

        if (times.size() < 2) {
            return rodada;
        }

        List<Time> embaralhados = new ArrayList<>(times);
        Collections.shuffle(embaralhados);
        rodadaAtual++;

        for (int i = 0; i + 1 < embaralhados.size(); i += 2) {
            Time mandante = embaralhados.get(i);
            Time visitante = embaralhados.get(i + 1);

            Integer golsMandante = gerarGols(mandante);
            Integer golsVisitante = gerarGols(visitante);

            Partida partida = new Partida(mandante, visitante, golsMandante, golsVisitante, rodadaAtual);
            partidas.add(partida);
            rodada.add(partida);
        }

        return rodada;
    }

    private Integer gerarGols(Time time) {
        Integer limite = time.getForcaFinal() / 20;
        return random.nextInt(limite + 1);
    }

    public List<LinhaTabela> classificar() {
        List<LinhaTabela> linhas = new ArrayList<>();

        for (Partida partida : partidas) {
            LinhaTabela mandante = buscarLinha(linhas, partida.getMandante());

            if (mandante == null) {
                mandante = new LinhaTabela(partida.getMandante());
                linhas.add(mandante);
            }

            mandante.registrarPartida(partida.getGolsMandante(), partida.getGolsVisitante());

            LinhaTabela visitante = buscarLinha(linhas, partida.getVisitante());

            if (visitante == null) {
                visitante = new LinhaTabela(partida.getVisitante());
                linhas.add(visitante);
            }

            visitante.registrarPartida(partida.getGolsVisitante(), partida.getGolsMandante());
        }

        ordenar(linhas);
        return linhas;
    }

    private LinhaTabela buscarLinha(List<LinhaTabela> linhas, Time time) {
        for (LinhaTabela linha : linhas) {
            if (linha.getTime().getSigla().equals(time.getSigla())) {
                return linha;
            }
        }

        return null;
    }

    private void ordenar(List<LinhaTabela> linhas) {
        for (int i = 0; i < linhas.size() - 1; i++) {
            for (int j = 0; j < linhas.size() - 1 - i; j++) {
                LinhaTabela atual = linhas.get(j);
                LinhaTabela proxima = linhas.get(j + 1);
                boolean trocar = false;

                if (atual.getPontos() < proxima.getPontos()) {
                    trocar = true;
                } else if (atual.getPontos().equals(proxima.getPontos())
                        && atual.getSaldo() < proxima.getSaldo()) {
                    trocar = true;
                }

                if (trocar) {
                    linhas.set(j, proxima);
                    linhas.set(j + 1, atual);
                }
            }
        }
    }

    public List<Time> getTimes() {
        return times;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }

    public Integer getRodadaAtual() {
        return rodadaAtual;
    }
}
