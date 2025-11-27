package padroescomportamentais.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveElogiarSuporte() {
        Cliente cliente = new Cliente();

        assertEquals(
                "A Central de Suporte agradece seu contato.\n" +
                        "O setor responsável respondeu conforme mensagem a seguir.\n" +
                        ">>O Setor de Suporte agradece seu elogio: Atendimento excelente",
                cliente.elogiarSuporte("Atendimento excelente")
        );
    }

    @Test
    void deveReclamarSuporte() {
        Cliente cliente = new Cliente();

        assertEquals(
                "A Central de Suporte agradece seu contato.\n" +
                        "O setor responsável respondeu conforme mensagem a seguir.\n" +
                        ">>O Setor de Suporte está analisando o problema reportado: Sistema fora do ar",
                cliente.reclamarSuporte("Sistema fora do ar")
        );
    }

    @Test
    void deveSugerirSuporte() {
        Cliente cliente = new Cliente();

        assertEquals(
                "A Central de Suporte agradece seu contato.\n" +
                        "O setor responsável respondeu conforme mensagem a seguir.\n" +
                        ">>O Setor de Suporte avaliará sua sugestão: Criar suporte via chat",
                cliente.sugerirSuporte("Criar suporte via chat")
        );
    }
}
