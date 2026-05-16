class Documento {
    private String titulo;
    private String conteudo;
    private String autor;

    public Documento(String titulo, String conteudo, String autor) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public void exibirDocumento() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Conteúdo: " + conteudo);
        System.out.println("---------------------------");
    }

    public MementoDocumento salvar() {
        return new MementoDocumento(titulo, conteudo, autor);
    }

    public void restaurar(MementoDocumento memento) {
        this.titulo = memento.getTitulo();
        this.conteudo = memento.getConteudo();
        this.autor = memento.getAutor();
    }
}