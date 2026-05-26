import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommandTest {

    private LampadaReceiver receptor;
    private ControleRemotoInvoker invocador;
    private Command comandoLigar;
    private Command comandoDesligar;

    @BeforeEach
    public void setUp() {
        receptor = new LampadaReceiver();
        invocador = new ControleRemotoInvoker();
        comandoLigar = new LigarLampadaCommand(receptor);
        comandoDesligar = new DesligarLampadaCommand(receptor);
    }

    @Test
    public void testLigarLampadaCommand() {
        invocador.setComando(comandoLigar);
        invocador.pressionarBotao();
        assertTrue(receptor.estaLigada());
    }

    @Test
    public void testDesligarLampadaCommand() {
        invocador.setComando(comandoLigar);
        invocador.pressionarBotao();

        invocador.setComando(comandoDesligar);
        invocador.pressionarBotao();
        assertFalse(receptor.estaLigada());
    }

    @Test
    public void testDesfazerLigarLampada() {
        invocador.setComando(comandoLigar);
        invocador.pressionarBotao();
        invocador.pressionarDesfazer();
        assertFalse(receptor.estaLigada());
    }

    @Test
    public void testDesfazerDesligarLampada() {
        invocador.setComando(comandoLigar);
        invocador.pressionarBotao();

        invocador.setComando(comandoDesligar);
        invocador.pressionarBotao();
        invocador.pressionarDesfazer();
        assertTrue(receptor.estaLigada());
    }
}