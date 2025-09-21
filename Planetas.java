public class Planetas extends CorposCelestes {
    private int qtdLuas;
    private Boolean aneis;
    private Boolean vida;
    private String sistemaPertencente;

    public Planetas(String nome, String localizacaoEspaco, Boolean produzLuz,
                    Float massa, Float diametro, String composicao, String orbita, int qtdLuas,
                    Boolean aneis, Boolean vida, String sistemaPertencente) {
        
      
        super(nome, localizacaoEspaco, produzLuz, massa, diametro, composicao, orbita);

        this.qtdLuas = qtdLuas;
        this.aneis = aneis;
        this.vida = vida;
        this.sistemaPertencente = sistemaPertencente;
    }


    public int getQtdLuas() {
        return this.qtdLuas;
    }

    public void setQtdLuas(int qtdLuas) {
        this.qtdLuas = qtdLuas;
    }

    public Boolean isAneis() {
        return this.aneis;
    }

    public Boolean getAneis() {
        return this.aneis;
    }

    public void setAneis(Boolean aneis) {
        this.aneis = aneis;
    }

    public Boolean isVida() {
        return this.vida;
    }

    public Boolean getVida() {
        return this.vida;
    }

    public void setVida(Boolean vida) {
        this.vida = vida;
    }

    public String getSistemaPertencente() {
        return this.sistemaPertencente;
    }

    public void setSistemaPertencente(String sistemaPertencente) {
        this.sistemaPertencente = sistemaPertencente;
    }

}