import java.util.Scanner;


public class PrincipalDaves
{
  public static void main(String[] args){
      Empresa emp = new Empresa();
      Scanner le = new Scanner(System.in);
      
      
      System.out.println("################## Cadastro Empresa #####################");
      System.out.print("## nome da empresa ");
      emp.setNome(le.nextLine());
      
      System.out.println("############### Funcionario ###################");
      
      while(true){
          Funcionario f = new Funcionario();
          System.out.print("## nome do Funcionario ");
          f.setNome(le.next());
          System.out.print("## numero de filhos ");
          f.setNumeroFilhos(le.nextInt());
           System.out.print("## tempo de empresa em anos");
          f.setTempoTrabalho(le.nextInt());
           System.out.print("## Salrio Base ");
           f.setSalarioBase(le.nextDouble());
           System.out.print("## E vendedor? "); 
           f.setEhVendedor(le.nextBoolean());         
           if(f.getEhVendedor()){
               System.out.print("## Total vendas");
               f.setTotalVendas(le.nextDouble());
           }
           
           System.out.println("#  chefia: (S) ou (N)");
           f.setEhChefia(le.next().equalsIgnoreCase("S"));
           System.out.println("#  Trabalha a noite: (S) ou (N)");
           f.setEhTrabalhadorNoturno(le.next().equalsIgnoreCase("S"));
           
           emp.addFuncionario(f);
           System.out.println(f.getNome() + " foi adicionado com sucesso");
           System.out.println("Salario " + f.salarioLiquido());
           System.out.println("#  Deseja sair? (S) ou (N)");
           if(le.next().equalsIgnoreCase("S")){
          break;
        }
      }
      System.out.println("O total de salrios pagos aos funcionarios ");
      System.out.println(emp.totalSalario());
       System.out.println("O maior salario dos funcionarios que no so chefes e ");
      System.out.println(emp.maiorSalarioSemChefia().getNome());
  }
}
