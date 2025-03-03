import java.util.Arraylist;
import java.util.ArrayList;


public class Empresa
{
    private String nome;
    ArrayList <Funcionario> func;
    
    public Empresa(){
        
    }
     public Empresa(String nome){
        this.func = new Arraylist<>();
        this.nome = nome;
    }
    
    
}
