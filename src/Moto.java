public class Moto extends Veiculo {
    private int cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao, double quilometragem, double valor, int cilindrada) {
        super(placa, modelo, anoFabricacao, quilometragem, valor);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    protected void verificarRevisao() {
        if (getQuilometragemAtual() >= 3000) {
            setStatus("manutencao");
            System.out.println("Moto atingiu limite 3000 km");
        }
    }

    @Override
    public double calcularSeguro() {
        return getValor() * 0.05;
    }
}