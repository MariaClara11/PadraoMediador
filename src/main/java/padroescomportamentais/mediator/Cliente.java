package padroescomportamentais.mediator;

public class Cliente {

    public String elogiarSuporte(String mensagem) {
        return CentralSuporte.getInstancia().receberElogioCliente(mensagem);
    }

    public String reclamarSuporte(String mensagem) {
        return CentralSuporte.getInstancia().receberReclamacaoCliente(mensagem);
    }

    public String sugerirSuporte(String mensagem) {
        return CentralSuporte.getInstancia().receberSugestaoCliente(mensagem);
    }
}
