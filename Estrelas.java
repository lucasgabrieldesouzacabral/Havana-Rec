public class Estrelas extends CorposCelestes {
    private String tipoEspectral;
    private Float luminosidade;
    private String estagioEvolutivo;
    private String tipo;
    private Float temperatura;

    public Estrelas(String nome, String localizacaoEspaco, Boolean produzLuz,
                    Float massa, Float diametro, String composicao, String orbita,
                    String tipoEspectral, Float luminosidade, String estagioEvolutivo,
                    String tipo, Float temperatura) {

        super(nome, localizacaoEspaco, produzLuz, massa, diametro, composicao, orbita);

        this.tipoEspectral = tipoEspectral;
        this.luminosidade = luminosidade;
        this.estagioEvolutivo = estagioEvolutivo;
        this.tipo = tipo;
        this.temperatura = temperatura;
    }


    public String getTipoEspectral() {
        return this.tipoEspectral;
    }

    public void setTipoEspectral(String tipoEspectral) {
        this.tipoEspectral = tipoEspectral;
    }

    public Float getLuminosidade() {
        return this.luminosidade;
    }

    public void setLuminosidade(Float luminosidade) {
        this.luminosidade = luminosidade;
    }

    public String getEstagioEvolutivo() {
        return this.estagioEvolutivo;
    }

    public void setEstagioEvolutivo(String estagioEvolutivo) {
        this.estagioEvolutivo = estagioEvolutivo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Float getTemperatura() {
        return this.temperatura;
    }

    public void setTemperatura(Float temperatura) {
        this.temperatura = temperatura;
    }


public void atualizaTipo() {
    if (this.getMassa() < 0.08f) {
        this.tipo = "Anã Marrom";
    } else if (this.getMassa() >= 0.08f && this.getMassa() < 0.5f) {
        this.tipo = "Anã Vermelha";
    } else if (this.getMassa() >= 0.5f && this.getMassa() < 10.0f) {
        this.tipo = "Sequencia principal";
    } else if (this.getMassa() >= 10.0f && this.getMassa() < 50.0f) {
        this.tipo = "Gigante azul";
    } else {
        this.tipo = "hipwrgigante";
    }
}

public String getTipo() {
    return this.tipo;
}
    
public Float calcularTempoVidaRestante() {
    if (this.getMassa() > 0) {
        return 10.0f / (float) Math.pow(this.getMassa(), 2.5);
    } else {
        return 0.0f;
    }
    }
}