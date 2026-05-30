import static org.junit.Assert.*;
import org.junit.Test;

public class ControleAcademicoServiceTest {

    @Test
    public void testCalcularMediaCorreta() {
        ControleAcademicoService service = new ControleAcademicoService();
        assertEquals(8.0, service.calcularMedia(7, 9), 0.01);
    }

    @Test
    public void testCalcularMediaComNotasIguais() {
        ControleAcademicoService service = new ControleAcademicoService();
        assertEquals(5.0, service.calcularMedia(5, 5), 0.01);
    }

    @Test
    public void testCalcularMediaComZero() {
        ControleAcademicoService service = new ControleAcademicoService();
        assertEquals(4.5, service.calcularMedia(0, 9), 0.01);
    }

    // Novo teste criado pelo aluno
    @Test
    public void testCalcularMediaComNotasAltas() {
        ControleAcademicoService service = new ControleAcademicoService();
        assertEquals(9.5, service.calcularMedia(10, 9), 0.01);
    }
}
