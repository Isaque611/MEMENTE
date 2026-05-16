public class Main {
    public static void main(String[] args) {

        Documento documento = new Documento(
                "Relatório",
                "Versão inicial do documento.",
                "Isaque"
        );

        HistoricoDocumento historico = new HistoricoDocumento();

        System.out.println("DOCUMENTO INICIAL");
        documento.exibirDocumento();

        historico.adicionarMemento(documento.salvar());
        System.out.println("Primeira versão salva.\n");

        documento.setConteudo("Conteúdo alterado pela primeira vez.");
        System.out.println("DOCUMENTO ALTERADO");
        documento.exibirDocumento();

        historico.adicionarMemento(documento.salvar());
        System.out.println("Segunda versão salva.\n");

        documento.setConteudo("Conteúdo alterado pela segunda vez.");
        System.out.println("DOCUMENTO ATUAL");
        documento.exibirDocumento();

        System.out.println("RESTAURANDO VERSÃO ANTERIOR...");
        documento.restaurar(historico.obterMemento(1));

        System.out.println("DOCUMENTO RESTAURADO");
        documento.exibirDocumento();

        System.out.println("RESTAURANDO VERSÃO MAIS ANTIGA...");
        documento.restaurar(historico.obterMemento(0));

        System.out.println("DOCUMENTO RESTAURADO NOVAMENTE");
        documento.exibirDocumento();
    }
}