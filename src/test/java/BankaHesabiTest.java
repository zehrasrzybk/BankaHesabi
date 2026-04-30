import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BankaHesabiTest {

    private BankaHesabi hesap;

    @BeforeEach
    void setup() {
        hesap = new BankaHesabi(1L, "TR1234", 1000.0);
    }

    //  PARAMETRELİ TESTLER

    @Test
    void paraYatirmaTesti() {
        hesap.paraYatir(200.0);
        assertEquals(1200.0, hesap.getBakiye());
    }

    @Test
    void paraCekmeTesti() {
        hesap.paraCek(300.0);
        assertEquals(700.0, hesap.getBakiye());
    }

    @Test
    void yetersizBakiyeTesti() {
        assertThrows(RuntimeException.class, () -> {
            hesap.paraCek(2000.0);
        });
    }

    //  PARAMETRESİZ TESTLER

    @Test
    void hesapOlustuMu() {
        assertNotNull(hesap);
    }

    @Test
    void baslangicBakiyesiDogruMu() {
        assertEquals(1000.0, hesap.getBakiye());
    }

    @Test
    void bakiyeNegatifOlmaz() {
        assertTrue(hesap.getBakiye() >= 0);
    }
}
