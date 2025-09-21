public class Asteroide extends CorposCelestes {
    private String tipoOrbita;
    private String grupoOrbita;
    private Boolean perigo;

    public Asteroide(String nome, String localizacaoEspaco, Boolean produzLuz,
                    Float massa, Float diametro, String composicao, String orbita,
                    String tipoOrbita, String grupoOrbita, Boolean perigo) {

        super(nome, localizacaoEspaco, produzLuz, massa, diametro, composicao, orbita);
        this.tipoOrbita = tipoOrbita;
        this.grupoOrbita = grupoOrbita;
        this.perigo = perigo;
       }

    public String getTipoOrbita() {
        return this.tipoOrbita;
    }

    public void setTipoOrbita(String tipoOrbita) {
        this.tipoOrbita = tipoOrbita;
    }

    public String getGrupoOrbita() {
        return this.grupoOrbita;
    }

    public void setGrupoOrbita(String grupoOrbita) {
        this.grupoOrbita = grupoOrbita;
    }

    public Boolean isPerigo() {
        return this.perigo;
    }

    public Boolean getPerigo() {
        return this.perigo;
    }

    public void setPerigo(Boolean perigo) {
        this.perigo = perigo;
    }



    public void verificarPerigo() {
        String grupoLowerCase = this.grupoOrbita.toLowerCase();
    

        if ((grupoLowerCase.equals("aten") || grupoLowerCase.equals("apollo")) && this.getDiametro() > 150.0f) {
            this.perigo = true;
            System.out.println(" O Asteroide " + this.getNome() + " e considerado perigoso!");
        } else {
            this.perigo = false;
            System.out.println(" O Asteroide " + this.getNome() + " nao e considerado perigoso.");
        }
    }
}