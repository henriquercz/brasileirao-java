package school.sptech;

public abstract class Time {

    private Integer id;
    private String nome;
    private String sigla;
    private String cidade;
    private Integer forca;

    public Time(String nome, String sigla, String cidade, Integer forca) {
        if (nome == null || nome.isBlank()) {
            throw new DadosInvalidosException("O nome do time é obrigatório.");
        }

        if (sigla == null || sigla.trim().length() != 3) {
            throw new DadosInvalidosException("A sigla deve ter exatamente 3 letras.");
        }

        if (cidade == null || cidade.isBlank()) {
            throw new DadosInvalidosException("A cidade do time é obrigatória.");
        }

        if (forca == null || forca < 1 || forca > 100) {
            throw new DadosInvalidosException("A força deve estar entre 1 e 100.");
        }

        this.nome = nome;
        this.sigla = sigla.trim().toUpperCase();
        this.cidade = cidade;
        this.forca = forca;
    }

    public abstract Integer getForcaFinal();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public Integer getForca() {
        return forca;
    }

    public void setForca(Integer forca) {
        this.forca = forca;
    }

    @Override
    public String toString() {
        return sigla + " | " + nome + " (" + cidade + ") | Força: " + forca;
    }
}
