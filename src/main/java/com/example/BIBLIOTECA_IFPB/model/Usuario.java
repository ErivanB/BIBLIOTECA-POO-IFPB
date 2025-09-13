package com.example.BIBLIOTECA_IFPB.model;

public enum Usuario {

    PROFESSOR("PROFESSOR"),
    ALUNO("ALUNO"),
    SERVIDOR("SERVIDOR");

    private String status;

    StatusDoUsuario(String status) {
        this.status = status;
    }

    public String getDescricao() {
        return status;
    }
}
