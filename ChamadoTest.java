import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ChamadoTest {
    
    @Test
    public void deveCriarChamadoComStatusAberto() {
        Chamado chamado = new Chamado(1L, "Sistema indisponível");
        assertEquals("ABERTO", chamado.getStatus());
    }

    @Test
    public void deveLancarErroQuandoTituloVazio() {
        // Testando a validação defensiva da qualidade do código
        Exception erro = assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(2L, "");
        });
        assertEquals("O título não pode ser vazio.", erro.getMessage());
    }
}
