public class BankaHesabi {

    private Long id;
    private String iban;
    private double bakiye;

    public BankaHesabi(Long id, String iban, double bakiye) {
        this.id = id;
        this.iban = iban;
        this.bakiye = bakiye;
    }

    public void paraYatir(double miktar) {
        bakiye += miktar;
    }

    public void paraCek(double miktar) {
        if (miktar > bakiye) {
            throw new RuntimeException("Yetersiz bakiye");
        }
        bakiye -= miktar;
    }

    public double getBakiye() {
        return bakiye;
    }
}
