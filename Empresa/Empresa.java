import java.util.ArrayList;


public class Empresa
{
    private String nome;
    private ArrayList <Funcionario> funcionarios;
    
    public Empresa(){
        
    }
     public Empresa(ArrayList funcionarios, String nome){
        funcionarios = new ArrayList<>();
        this.nome = nome;
    }
    public void addFuncionario(Funcionario func){
        this.funcionarios.add(func); 
    }
    public ArrayList <Funcionario> getFuncionarios(){
        return funcionarios;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public double totalsalarios(){
        double total = 0;
        for(int i = 0; i < funcionarios.size(); i++){
            total += funcionarios.get(i).salarioLiquido();
        }
        return total;
    }
    public Funcionario maiorSalarioSemChefia(){
        Funcionario maior= new Funcionario();
        
        /*for(int i = 0; i <funcionarios.size(); i++){
            if( !funcionarios.get(i).getEhChefe() && maior.salarioLiquido() <= 
            funcionarios.get(i).salarioLiquido()){
                maior = funcionarios.get(i);
            }
        }*/
        for(Funcionario f : funcionarios){
            if (!f.getEhChefe() && maior.salarioLiquido() <= f.salarioLiquido()){
                maior = f;
            }
        }
        return maior;
    }
}
