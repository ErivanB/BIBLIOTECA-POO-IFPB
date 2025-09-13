package com.example.BIBLIOTECA_IFPB.model;


public abstract class Obra {
    private String codigo;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private StatusObra status; // Enum para status

    // Construtor, getters e setters

    public abstract int getTempoEmprestimo(); // Polimorfismo
}
