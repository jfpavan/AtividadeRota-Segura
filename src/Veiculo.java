public abstract class Veiculo {
    private final String placa;
    private final int anoFabricacao;
    private String modelo;
    private double quilometragem;
    private double valor;
    private String status;

    public Veiculo(String placa, String modelo, int anoFabricacao, double quilometragem, double valor) {
    this.placa = placa;
    this.modelo = modelo;
    this.anoFabricacao = anoFabricacao;
    this.quilometragem = quilometragem;
    this.valor = valor;
    this.status = "disponivel";

    }
    public String getPlaca() {
        return placa;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getQuilometragemAtual() {
        return quilometragem;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    public void registrarRota(double km) {
        if (status.equals("manutencao")) {
            throw new IllegalStateException("Não é possível registrar a rota MANUTENCAO");
        }
        if (km <= 0) {
            throw new IllegalArgumentException("A quilometragem deve ser positiva.");
        }
        quilometragem += km;
        verificarRevisao();
    }

    protected abstract void verificarRevisao();

    public abstract double calcularSeguro();

    @Override
    public String toString() {
        return modelo + " - Placa: " + placa + " - Status: " + status + " - Quilometro: " + quilometragem;
    }
}



