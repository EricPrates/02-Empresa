import java.util.ArrayList;


public class Empresa
{
    private String nome;
    ArrayList <Funcionario> func;
    
    public Empresa(){
        
    }
     public Empresa(ArrayList func, String nome){
        func = new ArrayList<>();
        this.nome = nome;
    }
    public void addFuncionario(Funcionario fun){
        func.add(fun); 
    }
    
}
