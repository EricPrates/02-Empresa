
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
    {   if(salarioBase >= 0)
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
    
    public int getNumeroFilhos()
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
    public double getEhTrabalhadorNoturno(){
        return ehTrabalhadorNoturno ? salarioBase / 100 * 8: 0;        
    }
    public void setEhVendedor(boolean ehVendedor){
        this.ehVendedor = ehVendedor;
    }
    public boolean getEhVendedor(){
        return ehVendedor;
    }
    public void setEhChefia(boolean ehChefia){
        this.ehChefia = ehChefia;
    }
    public boolean getEhChefe(){
        return ehChefia;
    }
    public double getEhChefia(){
        double chefia;
        if(ehChefia){
            chefia = salarioBase/ 100 * 5;
            
        }
        else chefia =  0;
        return chefia;
    }
    public double calculaInss(){
        double inss;
         inss = salarioBase/100 * 13;
         return inss;
         
    }
    
    public double getComissaoVendas()
    {
        double comissao;
        if(ehVendedor)
        {
           comissao =  getTotalVendas()/100 * 10;
           return comissao;
        }
        else return 0;
    }
    public double calculaQuinquenio(){
        int  quinquenio = getTempoTrabalho() / 5;
         if(quinquenio >= 1 && getTempoTrabalho()% 5 == 0){
             return salarioBase / 100 * 3 * quinquenio;
         }
          else return 0;
        
    }
    
    public double bonusPorFilho(){
        return numeroFilhos <= 3 ? getNumeroFilhos() * 50 :  numeroFilhos * 50 * 3;
       
    }
    public double salarioLiquido(){
        double salarioLiquido = salarioBase - calculaInss() + getEhChefia()
        + getEhTrabalhadorNoturno() + bonusPorFilho() + getComissaoVendas() 
        + calculaQuinquenio();
        
        return salarioLiquido;
    }
    
    
    
}
