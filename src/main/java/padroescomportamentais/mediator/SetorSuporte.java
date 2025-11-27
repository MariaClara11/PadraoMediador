package padroescomportamentais.mediator;

public class SetorSuporte implements Setor {

    private static SetorSuporte instancia = new SetorSuporte();

    private SetorSuporte() {}

    public static SetorSuporte getInstancia() {
        return instancia;
    }

    @Override
    public String receberReclamacao(String mensagem) {
        return "O Setor de Suporte está analisando o problema reportado: " + mensagem;
    }

    @Override
    public String receberElogio(String mensagem) {
        return "O Setor de Suporte agradece seu elogio: " + mensagem;
    }

    @Override
    public String receberSugestao(String mensagem) {
        return "O Setor de Suporte avaliará sua sugestão: " + mensagem;
    }
}
