import java.util.Scanner;


public class Principal
{
    public static void main(String[]args)
    {
       Scanner le = new Scanner(System.in);
       Funcionario func = new Funcionario();
       Empresa emp = new Empresa();
       
       
       System.out.println("Qual o nome do funcionário ?");
       func.setNome(le.next());
       
       System.out.println("Qual o salario base do funcionario ?");
       func.setSalarioBase(le.nextInt());
       
       System.out.println("O funcionario possui cargo de chefia?(Sim/Nao)");
       String chef = le.next();
       if(chef.equalsIgnoreCase("Sim"))
        {
            func.setEhChefia(true);
        }
        else if(chef.equalsIgnoreCase("Não")){
            func.setEhChefia(false);
        }
        else 
        {
            System.out.println("Digite Sim ou Não");
        }
        
        
        System.out.println("O funcionario é trabalhador noturno? (Sim/Nao)");
        String noturno = le.next();
        if(noturno.equalsIgnoreCase("sim"))
        {
            func.setEhTrabalhadorNoturno(true);
        }
        else if(noturno.equalsIgnoreCase("não")){
            func.setEhTrabalhadorNoturno(false);
        }
        else 
        {
            System.out.println("Digite Sim ou Não");
        return;
        }
        
        
        System.out.println("Quantos filhos o trabalhador possui?");
        func.setNumeroFilhos(le.nextInt());
        
        System.out.println("O funcionário é vendedor?(Sim/Não)");
        String vend = le.next();
        
        if(vend.equalsIgnoreCase("sim"))
        {
            func.setEhTrabalhadorNoturno(true);
            System.out.println("Qual o valor total das vendas do funcionario?");
            func.setTotalVendas(le.nextDouble());
            
        }
        if(vend.equalsIgnoreCase("não")){
            func.setEhTrabalhadorNoturno(false);
        }
        else 
        {
            System.out.println("Digite Sim ou Não");
        return;
        }
        
        System.out.println("Quanto tempo de trabalho o funcionariopossui na empresa?");
        func.setTempoTrabalho(le.nextInt());
         
        System.out.println("O salário líquido do funcionário é " + func.salarioLiquido());
        emp.addFuncionario(func);
        
        
    }
}
