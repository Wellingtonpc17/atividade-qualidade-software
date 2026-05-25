public class Chamado {
    private Long id;
    private String titulo;
    private String status;

    public Chamado(Long id, String titulo) {
        // Validação defensiva (Garantia de Qualidade)
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        this.id = id;
        this.titulo = titulo;
        this.status = "ABERTO"; // Status padrão inicial
    }

    public void resolverChamado() {
        this.status = "RESOLVIDO";
    }

    public String getStatus() {
        return this.status;
    }
}
