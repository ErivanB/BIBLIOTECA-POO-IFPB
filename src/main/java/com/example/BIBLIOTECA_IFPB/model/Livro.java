package com.example.BIBLIOTECA_IFPB.model;

public class Livro extends Obra {
    @Override
    public int getTempoEmprestimo() {
        return 7; // Dias
    }
}


