public class circulo extends forma {
    private double raio;

    public circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2); // $$Area = \pi \cdot r^2$$
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio; // $$Perimetro = 2\pi \cdot r$$
    }
}
