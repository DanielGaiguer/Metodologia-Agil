
package com.main.metodologia_agil.model;

public class DepartamentoDTO {
    private Integer id;
    private String nome;
    private int andar;

    public DepartamentoDTO() {
    }

    public DepartamentoDTO(Integer id, String nome, int andar) {
        this.id = id;
        this.nome = nome;
        this.andar = andar;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }  
}
