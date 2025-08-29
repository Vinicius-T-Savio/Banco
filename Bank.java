import java.util.Scanner;
public class bank {
static double conta = 1206.80;
public static void main(String args[]){
Scanner kl = new Scanner(System.in);
int i = 1;
System.out.println("Bem vindo ao banco XXXX");
do{
System.out.println("saldo - sacar - salario - sair");
System.out.print("Escolha: ");
String jog = kl.nextLine();
switch (jog){
case "saldo": Saldo();
break;
case "sacar": Sacar();
break;
case "salario": Ganhar();
break;
case "sair": System.exit(0);
break;
default:System.out.println("de uma escolha valida!");
}
}while(i > 0);
    }
static void Saldo(){
System.out.println("Seu saldo: " + conta);
}
static void Sacar(){
Scanner op = new Scanner(System.in);
System.out.println("Informe a quantidade: ");
double qtd = op.nextDouble();
double bom = conta - qtd;
conta = bom;
if(qtd > conta){
System.out.println("quantidade maior que saldo.");
System.exit(0);
} else {
System.out.println("transacao concluida!");
System.out.println("saldo resultante: " + conta);
}
}
static void Ganhar(){
System.out.println("Salario ganho");
double salario = 1512.0;
double res = conta + salario;
conta = res;
System.out.println("saldo resultante: " + res);
}


}
