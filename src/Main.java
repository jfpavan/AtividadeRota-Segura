public class Main {
    public static void main(String[] args) {
        Moto moto1 = new Moto("POR-2134", "CG", 2023, 800, 22500, 150);
        Caminhao caminhao1 = new Caminhao("DRP-4040", "Volvao", 2020, 9500, 480000, 27, 6);

        System.out.println("Sistema de Frota - Rota");

        System.out.println("Cadastro dos veículos:");
        System.out.println("- " + moto1);
        System.out.println("- " + caminhao1);
        System.out.println();

        System.out.println("Registrando percurso da moto...");
        moto1.registrarRota(2500);
        System.out.println("Quilometragem atual: " + moto1.getQuilometragemAtual() + " km");
        System.out.println("Situação atual: " + moto1.getStatus());
        System.out.println("Valor estimado do seguro: R$ " + moto1.calcularSeguro());
        System.out.println();

        System.out.println("Registrando rotas do caminhão...");
        caminhao1.registrarTransporte(300, 700);
        caminhao1.registrarTransporte(250, 400);
        System.out.println("Carga total transportada: " + caminhao1.getCargaTransportada() + " toneladas");
        System.out.println("Quilometragem atual: " + caminhao1.getQuilometragemAtual() + " km");
        System.out.println("Situação atual: " + caminhao1.getStatus());
        System.out.println("Valor estimado do seguro: R$ " + caminhao1.calcularSeguro());
        System.out.println();

        System.out.println("=== Fim da simulação ===");
    }
}