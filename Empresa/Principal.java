import java.util.Scanner;


public class Principal
{
    public static void main(String[]args)
    {
       Scanner le = new Scanner(System.in);
       Funcionario func = new Funcionario();
       
       System.out.println("Qual o nome do funcionário ?");
       func.setNome(le.next());
       
       System.out.println("Qual o salario base do funcionario ?");
       func.setSalarioBase(le.nextInt());
       
       System.out.println("O funcionario possui cargo de chefia?(S/N)");
       String chef = le.next();
       if(chef.equalsIgnoreCase("s"))
        {
            func.setEhChefia(true);
        }
        if(chef.equalsIgnoreCase("n")){
            func.setEhChefia(false);
        }
        else 
        {
            System.out.println("Digite S ou N");
        return;
        }
        
        
        System.out.println("O funcionario é trabalhador noturno? (S/N)");
        String noturno = le.next();
        if(noturno.equalsIgnoreCase("s"))
        {
            func.setEhTrabalhadorNoturno(true);
        }
        if(noturno.equalsIgnoreCase("n")){
            func.setEhTrabalhadorNoturno(false);
        }
        else 
        {
            System.out.println("Digite S ou N");
        return;
        }
        
        
        System.out.println("Quantos filhos o trabalhador possui?");
        func.setNumeroFilhos(le.nextInt());
        
        System.out.println("O funcionário é vendedor?(S/N)");
        String vend = le.next();
        
        if(vend.equalsIgnoreCase("s"))
        {
            func.setEhTrabalhadorNoturno(true);
            System.out.println("Qual o valor total das vendas do funcionario?");
            func.setTotalVendas(le.nextDouble());
            
        }
        if(vend.equalsIgnoreCase("n")){
            func.setEhTrabalhadorNoturno(false);
        }
        else 
        {
            System.out.println("Digite S ou N");
        return;
        }
        
        System.out.println("Quanto tempo de trabalho o funcionariopossui na empresa?");
        func.setTempoTrabalho(le.nextInt());
         
        System.out.println("O salário líquido do funcionário é " + func.salarioLiquido());
        
        
    }
}
