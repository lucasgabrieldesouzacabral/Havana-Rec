public class App {
    public static void main(String[] args) {

        Planetas terra = new Planetas("Terra", "Via Láctea", false, 
                                      5.972e24f, 12742.0f, "rocha e metal", "Sol ",
                                      1, false, true, "Sistema Solar");
        Planetas venus = new Planetas("Venus", "Via Láctea", false, 
                                      4.867e24f, 12104.0f, "rocha e metal", "Sol",
                                      0, false, false, "Sistema Solar");


        Estrelas sol = new Estrelas("Sol", "Via Láctea", true, 
                                    1.0f, 1392700.0f, "hidrogênio e hélio", "Centro Galáctico",
                                    "G2V", 1.0f, "Sequência Principal", "Anã Amarela", 5772.0f);
        Estrelas proximaCentauri = new Estrelas("Proxima Centauri", "Via Láctea", true, 
                                                0.1221f, 200000.0f, "hidrogênio e hélio", "Alfa Centauri",
                                                "M5.5V", 0.0017f, "Sequência Principal", "Anã Vermelha", 3042.0f);


        Asteroide bennu = new Asteroide("Bennu", "Sistema Solar", false, 
                                        7.329e10f, 492.0f, "carbonáceo", "Sol",
                                        "Apolon", "Apollo", true);
        Asteroide apophis = new Asteroide("Apophis", "Sistema Solar", false, 
                                          2.7e10f, 370.0f, "rocha", "Sol",
                                          "Aten", "Aten", true);

        System.out.println("Informacoes dos corpos celestes:");
        System.out.println("Nome do Planeta 1: " + terra.getNome());
        System.out.println("localizacao do Planeta " + terra.getNome() + ": " + terra.getLocalizacaoEspaco());
        System.out.println("Produz luz? " + terra.isProduzLuz());
        System.out.println("Massa do Planeta " + terra.getNome() + ": " + terra.getMassa());
        System.out.println("Diametro do Planeta " + terra.getNome() + ": " + terra.getDiametro());
        System.out.println("Composicao do Planeta " + terra.getNome() + ": " + terra.getComposicao());
        System.out.println("Orbita do Planeta " + terra.getNome() + ": " + terra.getOrbita());
        System.out.println("Quantidade de luas do Planeta " + terra.getNome() + ": " + terra.getQtdLuas());
        System.out.println("Possui aneis? " + terra.getAneis());
        System.out.println("Possui vida? " + terra.getVida());
        System.out.println("Sistema pertencente do Planeta " + terra.getNome() + ": " + terra.getSistemaPertencente());
        System.out.println();
        System.out.println("Nome do Planeta 2: " + venus.getNome());
        System.out.println("localizacao do Planeta " + venus.getNome() + ": " + venus.getLocalizacaoEspaco());
        System.out.println("Produz luz? " + venus.isProduzLuz());
        System.out.println("Massa do Planeta " + venus.getNome() + ": " + venus.getMassa());
        System.out.println("Diametro do Planeta " + venus.getNome() + ": " + venus.getDiametro());
        System.out.println("Composicao do Planeta " + venus.getNome() + ": " + venus.getComposicao());
        System.out.println("Orbita do Planeta " + venus.getNome() + ": " + venus.getOrbita());
        System.out.println("Quantidade de luas do Planeta " + venus.getNome() + ": " + venus.getQtdLuas());
        System.out.println("Possui aneis? " + venus.getAneis());
        System.out.println("Possui vida? " + venus.getVida());
        
        System.out.println("\nNome da Estrela 1: " + sol.getNome());
        System.out.println("localizacao da Estrela " + sol.getNome() + ": " + sol.getLocalizacaoEspaco());
        System.out.println("Massa da Estrela " + sol.getNome() + ": " + sol.getMassa());
        System.out.println("Diametro da Estrela " + sol.getNome() + ": " + sol.getDiametro());
        System.out.println("Composicao da Estrela " + sol.getNome() + ": " + sol.getComposicao());
        System.out.println("Orbita da Estrela " + sol.getNome() + ": " + sol.getOrbita());
        System.out.println("Tipo espectral da Estrela " + sol.getNome() + ": " + sol.getTipoEspectral());
        System.out.println("Luminosidade da Estrela " + sol.getNome() + ": " + sol.getLuminosidade());
        System.out.println("Estagio evolutivo da Estrela " + sol.getNome() + ": " + sol.getEstagioEvolutivo());
        System.out.println("Temperatura da Estrela " + sol.getNome() + ": " + sol.getTemperatura());
        sol.atualizaTipo();
        System.out.println("Tipo da estrela: " + sol.getTipo());
        System.out.println("Tempo de vida restante da estrela: " + sol.calcularTempoVidaRestante() + " bilhoes de anos");

        System.out.println("");
        System.out.println("\nNome da Estrela 2: " + proximaCentauri.getNome());
        System.out.println("localizacao da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getLocalizacaoEspaco());
        System.out.println("Produz luz? " + proximaCentauri.isProduzLuz());
        System.out.println("Tipo da estrela " + proximaCentauri +": " + proximaCentauri.getTipo());
        System.out.println("Tempo de vida restante da estrela: " + proximaCentauri.calcularTempoVidaRestante() + " bilhoes de anos");
        System.out.println("Massa da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getMassa());
        System.out.println("Diametro da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getDiametro());
        System.out.println("Composicao da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getComposicao());
        System.out.println("Orbita da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getOrbita());
        System.out.println("Tipo espectral da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getTipoEspectral());
        System.out.println("Luminosidade da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getLuminosidade());
        System.out.println("Estagio evolutivo da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getEstagioEvolutivo());
        System.out.println("Temperatura da Estrela " + proximaCentauri.getNome() + ": " + proximaCentauri.getTemperatura());
        proximaCentauri.atualizaTipo();
        System.out.println();
        
        
        System.out.println("\nNome do Asteroide 1: " + bennu.getNome());
        System.out.println("localizacao do Asteroide " + bennu.getNome() + ": " + bennu.getLocalizacaoEspaco());
        System.out.println("Produz luz? " + bennu.isProduzLuz());
        System.out.println("Massa do Asteroide " + bennu.getNome() + ": " + bennu.getMassa());
        System.out.println("Diametro do Asteroide " + bennu.getNome() + ": " + bennu.getDiametro());
        System.out.println("Composicao do Asteroide " + bennu.getNome() + ": " + bennu.getComposicao());
        System.out.println("Orbita do Asteroide " + bennu.getNome() + ": " + bennu.getOrbita());
        System.out.println("Tipo de orbita do Asteroide " + bennu.getNome() + ": " + bennu.getTipoOrbita());
        System.out.println("Grupo de orbita do Asteroide " + bennu.getNome() + ": " + bennu.getGrupoOrbita());
        bennu.verificarPerigo();


        System.out.println("\nNome do Asteroide 2: " + apophis.getNome());
        System.out.println("localizacao do Asteroide " + apophis.getNome() + ": " + apophis.getLocalizacaoEspaco());
        System.out.println("Produz luz? " + apophis.isProduzLuz());
        System.out.println("Massa do Asteroide " + apophis.getNome() + ": " + apophis.getMassa());
        System.out.println("Diametro do Asteroide " + apophis.getNome() + ": " + apophis.getDiametro());
        System.out.println("Composicao do Asteroide " + apophis.getNome() + ": " + apophis.getComposicao());
        System.out.println("Orbita do Asteroide " + apophis.getNome() + ": " + apophis.getOrbita());
        System.out.println("Tipo de orbita do Asteroide " + apophis.getNome() + ": " + apophis.getTipoOrbita());
        System.out.println("Grupo de orbita do Asteroide " + apophis.getNome() + ": " + apophis.getGrupoOrbita());
        apophis.verificarPerigo();
    }
}