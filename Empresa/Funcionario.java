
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
    
    public Funcionario(double salarioBase,int numeroFilhos,boolean ehTrabalhadorNoturno,
    boolean ehVendedor,
    boolean ehChefia, double totalVendas,int tempoTrabalho, String nome){
        this.nome = nome;
        this.numeroFilhos = numeroFilhos;
        this.salarioBase = salarioBase;
        this.ehTrabalhadorNoturno = ehTrabalhadorNoturno;
        this.ehVendedor= ehVendedor;
        this.ehChefia = ehChefia;
        this.totalVendas = totalVendas;
        
        
    }
    
    public void setSalarioBase(double salarioBase)
    {
        this.salarioBase = salarioBase;
    }
    
    public double getSalarioBase()
    {
        return salarioBase;
    }
    
    public void setNome(String nome)
    {
        this.nome = nome;
    }
    
    public String getNome()
    {
        return nome;
    }
    
    public void setNumeroFilhos(int numeroFilhos)
    {
        this.numeroFilhos = numeroFilhos;
    }
    
    public int getNumero()
    {
        return numeroFilhos;
    }
    public void setTempoTrabalho(int tempoTrabalho)
    {
        this.tempoTrabalho = tempoTrabalho;
    }
    
    public int getTempoTrabalho()
    {
        return tempoTrabalho;
    }
    
      public void setTotalVendas(double totalVendas)
    {
        this.totalVendas = totalVendas;
    }
    
    public double getTotalVendas()
    {
        return totalVendas;
    }
    
    public void setEhTrabalhadorNoturno(boolean ehTrabalhadorNoturno){
        this.ehTrabalhadorNoturno = ehTrabalhadorNoturno;
    }
    public boolean getEhTrabalhadorNoturno(){
        if(ehTrabalhadorNoturno)
        {
            
        }
    }
    public void setEhVendedor(boolean ehVendedor){
        this.ehVendedor = ehVendedor;
    }
    public boolean getEhVendedor(){
        return ehVendedor;
    }
    public void setEhVendedor(boolean ehVendedor){
        this.ehVendedor = ehVendedor;
    }
    public double getEhChefia(){
        double chefia;
        if(ehChefia){
            chefia = salarioBase()/ 100 * 5;
            return chefia;
        }
        return 0;
    }
    public double calculaInss(){
        double inss;
         inss = salarioBase/100 * 13;
         return inss;
         
    }
        
    public double salarioLiquido(){
        double salarioLiquido = salarioBase() - calculaInss() + getEhChefia()
        + getEhTrabalhadorNoturno() + 
    }
    
    
    
}
