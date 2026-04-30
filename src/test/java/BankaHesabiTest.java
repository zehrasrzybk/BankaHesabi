import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

public class BankaHesabiTest {

    private BankaHesabi hesap;

    @BeforeEach
    void setup() {
        hesap = new BankaHesabi(1L, "TR1234", 1000.0);
    }

    //  PARAMETRELİ TESTLER

    @ParameterizedTest
    @ValueSource(doubles = {100, 200, 300})
    void paraYatirmaTesti(double miktar) {
        BankaHesabi hesap = new BankaHesabi(1L, "TR1234", 1000.0);

        hesap.paraYatir(miktar);

        assertEquals(1000.0 + miktar, hesap.getBakiye());
    }

    @ParameterizedTest
    @CsvSource({
            "100, 900",
            "200, 800",
            "300, 700"
    })
    void paraCekmeTesti(double cekilen, double beklenen) {
        BankaHesabi hesap = new BankaHesabi(1L, "TR1234", 1000.0);

        hesap.paraCek(cekilen);

        assertEquals(beklenen, hesap.getBakiye());
    }

    @ParameterizedTest
    @ValueSource(doubles = {1500, 2000, 3000})
    void yetersizBakiyeTesti(double miktar) {
        BankaHesabi hesap = new BankaHesabi(1L, "TR1234", 1000.0);

        assertThrows(RuntimeException.class, () -> {
            hesap.paraCek(miktar);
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
