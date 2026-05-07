import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();


    public Biblioteca(){

        Autor autor1 = new Autor(1, "Machado de Assis", LocalDate.of(1839, 6, 21));
        Autor autor2 = new Autor(2, "Clarice Lispector", LocalDate.of(1920, 12, 10));
        Autor autor3 = new Autor(3, "George Orwell", LocalDate.of(1903, 6, 25));
        
        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);

        Livro livro1 = new Livro(
            1,
            "Dom Casmurro",
            "Machado de Assis",
            true,
            LocalDateTime.now(),
            LocalDateTime.now()
        );

        Livro livro2 = new Livro(
            2,
            "A Hora da Estrela",
            "Clarice Lispector",
            true,
            LocalDateTime.now(),
            LocalDateTime.now()
        );

        Livro livro3 = new Livro(
            3,
            "1984",
            "George Orwell",
            true,
            LocalDateTime.now(),
            LocalDateTime.now()
        );

        livros.add(livro1);
        livros.add(livro2);
        livros.add(livro3);

    }

    public List<Livro> getLivros(){
        return livros;
    }

    public void setLivros(List<Livro> livros){
        this.livros = livros;
    }

    public List<Autor> getAutores(){
        return autores;
    }

    public void setAutores(List<Autor> autores){
        this.autores = autores;
    }

    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }

    public void setEmprestimos(List<Emprestimo> emprestimos){
        this.emprestimos = emprestimos;
    }
    
       
}
