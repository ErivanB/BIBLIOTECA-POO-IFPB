package com.example.BIBLIOTECA_IFPB.model;

public enum StatusDaObra {

    DIPONIVEL("livro disponivel"),
    INDISPONIVEL("EXEMPLAR ESTÁ EMPRESTADO"),
    INEXISTENTE("NÃO FAZ PARTE DO ACERVO");

    private String descricao;
    StatusDaObra(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
