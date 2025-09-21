public class CorposCelestes {
    private String nome;
    private String localizacaoEspaco;
    private Boolean produzLuz;
    private Float massa;
    private Float diametro;
    private String composicao;
    private String orbita;

    public CorposCelestes(String nome, String localizacaoEspaco, Boolean produzLuz,
                          Float massa, Float diametro, String composicao, String orbita) {
        this.nome = nome;
        this.localizacaoEspaco = localizacaoEspaco;
        this.produzLuz = produzLuz;
        this.massa = massa;
        this.diametro = diametro;
        this.composicao = composicao;
        this.orbita = orbita;
    }

    public String getNome() { return this.nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLocalizacaoEspaco() { return this.localizacaoEspaco; }
    public void setLocalizacaoEspaco(String localizacaoEspaco) { this.localizacaoEspaco = localizacaoEspaco; }

    public Boolean isProduzLuz() { return this.produzLuz; }

    public void setProduzLuz(Boolean produzLuz) { this.produzLuz = produzLuz; }

    public Float getMassa() { return this.massa; }
    public void setMassa(Float massa) { this.massa = massa; }

    public Float getDiametro() { return this.diametro; }
    public void setDiametro(Float diametro) { this.diametro = diametro; }

    public String getComposicao() { return this.composicao; }
    public void setComposicao(String composicao) { this.composicao = composicao; }

    public String getOrbita() { return this.orbita; }
    public void setOrbita(String orbita) { this.orbita = orbita; }
}