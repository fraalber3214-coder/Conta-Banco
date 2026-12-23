import  java.util.Scanner; 
public class ContaTerminal {
    public static void main(String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);
    int numero;
    String nomecliente;
    String agencia;
    double saldo;
    System.out.println("Digite seu nome");
   nomecliente = scanner .nextLine();
    System.out.println("digite sua agencia");
   agencia =  scanner .nextLine();
     System.out.println("Digite seu numero");
     numero= scanner .nextInt();
      System.out.println("Digite seu saldo");
       saldo = scanner .nextDouble();
       scanner.close();
    }
}
