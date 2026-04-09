public abstract class forma implements desenho {
    
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    @Override
    public void exibirInformacoes() {
        System.out.println("Tipo: " + this.getClass().getSimpleName());
        System.out.printf("Área: %.2f\n", calcularArea());
        System.out.printf("Perímetro: %.2f\n", calcularPerimetro());
        System.out.println("------------------------------");
    }

}
