import java.time.LocalDateTime;

public class Emprestimo {

    private int id;
    private Livro tituLivro;
    private String nomeCliente;
    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataDevolucao;

    public Emprestimo(int id, Livro tituLivro, String nomeCliente, LocalDateTime dataEmprestimo, LocalDateTime dataDevolucao){
        this.id = id;
        this.tituLivro = tituLivro;
        this.nomeCliente = nomeCliente;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao =  dataDevolucao;
    }

    public int getId(){
        return id;
    }

    public void  setId(int id){
        this.id = id;
    }

    public Livro getTituloLivro(){
        return tituLivro;
    }

    public void setTituloLivro(Livro tituloLivro){
        this.tituLivro = tituloLivro;
    }

    public String getNomeCLiente(){
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente){
        this.nomeCliente =  nomeCliente;
    }

    private LocalDateTime getDataEmprestimo(){
        return dataEmprestimo;
    }

    private LocalDateTime getDataDevolucao(){
        return dataDevolucao;
    }

    private void setDataDevolucao(LocalDateTime dataDevolucao){
        this.dataDevolucao =  dataDevolucao;
    }
}
