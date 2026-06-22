import java.time.LocalDateTime;

public class Livro {

    private int id;
    private String tituloLivro;
    private String autor;
    private boolean disponivel;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;

    public Livro(int id, String tituloLivro, String autor, boolean disponivel, LocalDateTime dataCadastro, LocalDateTime dataAtualizacao ){
        this.id = id;
        this.tituloLivro = tituloLivro;
        this.autor = autor;
        this.disponivel = disponivel;
        this.dataCadastro = dataCadastro;
        this.dataAtualizacao = dataAtualizacao;
    }

    @Override
    public String toString(){
        return "ID: " + id +
               " | Título: " + tituloLivro +
               " | Autor: "  + autor +
               " | Disponivel: " + disponivel;
    }

    
    

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTituloLivro(){
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro){
        this.tituloLivro = tituloLivro;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public boolean getDisponivel(){
        return disponivel;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }

    public LocalDateTime getDataCadastro(){
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro){
        this.dataCadastro = dataCadastro;
    }

    public LocalDateTime getDataAtualizacao(){
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao){
        this.dataAtualizacao = dataAtualizacao;
    }    
}
