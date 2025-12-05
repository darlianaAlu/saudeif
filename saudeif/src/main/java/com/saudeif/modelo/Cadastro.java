package com.saudeif.modelo;

public class Cadastro {

    private Long id;
    private String nome;
    private String email;
    private String whatsapp;
    private String mensagem;

    
    
    public Cadastro() {
		super();
	}


	// Construtor sem ID (inserção)
    public Cadastro(String nome, String email, String whatsapp, String mensagem) {
        this.nome = nome;
        this.email = email;
        this.whatsapp = whatsapp;
        this.mensagem = mensagem;
    }
 
    // Construtor com ID (inserção)
    public Cadastro(long id, String nome, String email, String whatsapp, String mensagem) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.whatsapp = whatsapp;
        this.mensagem = mensagem;
    }



    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id2) { this.id = id2; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWhatsapp() { return whatsapp; }
    public void setWhatsapp(String whatsapp) { this.whatsapp = whatsapp; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}
