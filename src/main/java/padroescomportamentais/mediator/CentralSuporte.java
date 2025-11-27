package padroescomportamentais.mediator;

public class CentralSuporte {

    private static CentralSuporte instancia = new CentralSuporte();

    private CentralSuporte() {}

    public static CentralSuporte getInstancia() {
        return instancia;
    }

    public String receberElogioCliente(String mensagem) {
        return "A Central de Suporte agradece seu contato.\n" +
                "O setor responsável respondeu conforme mensagem a seguir.\n" +
                ">>" + SetorSuporte.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoCliente(String mensagem) {
        return "A Central de Suporte agradece seu contato.\n" +
                "O setor responsável respondeu conforme mensagem a seguir.\n" +
                ">>" + SetorSuporte.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoCliente(String mensagem) {
        return "A Central de Suporte agradece seu contato.\n" +
                "O setor responsável respondeu conforme mensagem a seguir.\n" +
                ">>" + SetorSuporte.getInstancia().receberSugestao(mensagem);
    }
}
