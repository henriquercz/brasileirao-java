package school.sptech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class TimeDao {

    public void salvar(Time time) {
        String sql = "INSERT INTO time (tipo, nome, sigla, cidade, forca, qtd_titulos, anos_serie_a) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String tipo;
        Integer qtdTitulos = null;
        Integer anosSerieA = null;

        if (time instanceof TimeTradicional) {
            tipo = "TRADICIONAL";
            TimeTradicional tradicional = (TimeTradicional) time;
            qtdTitulos = tradicional.getQtdTitulos();
        } else {
            tipo = "EMERGENTE";
            TimeEmergente emergente = (TimeEmergente) time;
            anosSerieA = emergente.getAnosSerieA();
        }

        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, tipo);
            comando.setString(2, time.getNome());
            comando.setString(3, time.getSigla());
            comando.setString(4, time.getCidade());
            comando.setInt(5, time.getForca());

            if (qtdTitulos == null) {
                comando.setNull(6, Types.INTEGER);
            } else {
                comando.setInt(6, qtdTitulos);
            }

            if (anosSerieA == null) {
                comando.setNull(7, Types.INTEGER);
            } else {
                comando.setInt(7, anosSerieA);
            }

            comando.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar time: " + e.getMessage());
        }
    }

    public List<Time> listar() {
        String sql = "SELECT * FROM time ORDER BY nome";
        List<Time> times = new ArrayList<>();

        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                times.add(montarTime(resultado));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar times: " + e.getMessage());
        }

        return times;
    }

    public List<Time> buscar(String termo) {
        String sql = "SELECT * FROM time WHERE nome LIKE ? OR sigla LIKE ? ORDER BY nome";
        List<Time> times = new ArrayList<>();

        try (Connection conexao = Conexao.abrir();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, "%" + termo + "%");
            comando.setString(2, "%" + termo + "%");

            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    times.add(montarTime(resultado));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar times: " + e.getMessage());
        }

        return times;
    }

    private Time montarTime(ResultSet resultado) throws SQLException {
        String tipo = resultado.getString("tipo");
        String nome = resultado.getString("nome");
        String sigla = resultado.getString("sigla");
        String cidade = resultado.getString("cidade");
        Integer forca = resultado.getInt("forca");

        Time time;

        if (tipo.equals("TRADICIONAL")) {
            Integer qtdTitulos = resultado.getInt("qtd_titulos");
            time = new TimeTradicional(nome, sigla, cidade, forca, qtdTitulos);
        } else {
            Integer anosSerieA = resultado.getInt("anos_serie_a");
            time = new TimeEmergente(nome, sigla, cidade, forca, anosSerieA);
        }

        time.setId(resultado.getInt("id"));
        return time;
    }
}
