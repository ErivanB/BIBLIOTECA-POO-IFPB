package com.example.BIBLIOTECA_IFPB.model;


public class Revista extends Obra {
    @Override
    public int getTempoEmprestimo() {
        return 3; // Dias
    }
}
