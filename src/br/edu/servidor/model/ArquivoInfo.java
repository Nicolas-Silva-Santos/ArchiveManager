package br.edu.servidor.model;

public class ArquivoInfo {
    private String nome;
    private String tipo;
    private double tamanho;
    private int downloads;

    public ArquivoInfo(String nome, String tipo, double tamanho, int downloads) {
        this.nome = nome;
        this.tipo = tipo;
        this.tamanho = tamanho;
        this.downloads = downloads;
    }

    public int getDownloads() {
        return downloads;
    }
    public String getNome() {
        return nome;
    }
    public double getTamanho() {
        return tamanho;
    }
    public String getTipo() {
        return tipo;
    }

    public void incrementarDownload(){
        downloads++;
    }

    public String getTamanhoFormatado() { 
        if (tamanho < 1024) { 
            return tamanho + " B"; 
            } else if (tamanho < 1024 * 1024) { 
            return String.format("%.2f KB", tamanho / 1024.0); 
            } else { 
            return String.format("%.2f MB", tamanho / (1024.0 * 1024.0)); 
        } 
    }
}
