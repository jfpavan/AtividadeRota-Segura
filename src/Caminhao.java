public class Caminhao extends Veiculo {
    private double capacidadeCarga;
    private int qtdEixos;
    private double cargaTransportada;

    public Caminhao(String placa, String modelo, int anoFabricacao, double quilometragem, double valor, double capacidadeCarga, int qtdEixos) {
        super(placa, modelo, anoFabricacao, quilometragem, valor);
        this.capacidadeCarga = capacidadeCarga;
        this.qtdEixos = qtdEixos;
        this.cargaTransportada = 0;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public int getQtdEixos() {
        return qtdEixos;
    }

    public double getCargaTransportada() {
        return cargaTransportada;
    }

    public void registrarTransporte(double toneladas, double km) {
        if (getStatus().equals("manutencao")) {
            throw new IllegalStateException("Caminhão em manutenção");
        }
        cargaTransportada += toneladas;
        registrarRota(km);
    }

    @Override
    protected void verificarRevisao() {
        if (getQuilometragemAtual() >= 10000 || cargaTransportada >= 500) {
            setStatus("manutencao");
            System.out.println("Caminhão atingiu limite de revisão");
        }
    }

    @Override
    public double calcularSeguro() {
        return (getValor() * 0.02) + (50 * capacidadeCarga);
    }
}