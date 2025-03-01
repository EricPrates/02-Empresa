
public class Funcionario
{
    private double salarioBase;
    private int numeroFilhos;
    private boolean ehTrabalhadorNoturno, ehVendedor, ehChefia;
    private double totalVendas;
    private int tempoTrabalho;
    private String nome;
    
    
    public Funcionario(){
        
    }
    
    public Funcionario(double salarioBase,int numeroFilhos,boolean ehTrabalhadorNoturno,boolean ehVendedor,
    boolean ehChefia, double totalVendas,int tempoTrabalho, String nome){
        this.nome = nome;
        this.numeroFilhos = numeroFilhos;
        this.salarioBase = salarioBase;
        this.ehTrabalhadorNoturno = ehTrabalhadorNoturno;
        this.ehVendedor= ehVendedor;
        this.ehChefia = ehChefia;
        this.totalVendas = totalVendas;
        this.nome = nome;
        
    }
    
    public double salarioLiquido(){
        return 0;
    }
    
}
