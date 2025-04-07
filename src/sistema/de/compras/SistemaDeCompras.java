package sistema.de.compras;

import java.util.Scanner;


public class SistemaDeCompras {


    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int menuOpcao,qntCompra;
    double pedido;
    String resp,pedidoOutro;
    
    
    do {
        System.out.println("Menu cafe da manha");
        System.out.println();
        System.out.println(" [1] Expresso: R$4,00 \n [2] Pao na chapa: R$2,50 \n [3] Achocolatado: R$5,00 "
                + "\n [4] Misto quente: R$3,50 \n [5] Pao de queijo: R$2,00 ");
        System.out.println(" \n Digite o numero do que voce deseja");
        menuOpcao = sc.nextInt();
        pedido = 0.0;
                
       
       
        resp = "Sim";
      
 do { 
     
 
                switch (menuOpcao) {
                        case 1:
                            System.out.println("Quantos expressos voce gostaria de pedir?");
                            qntCompra = sc.nextInt();
                            pedido = pedido + (4.0 * qntCompra);
                            System.out.println("Gostaria de pedir algo a mais? \n [Sim] \n [Nao] ");
                            resp = sc.next();
                            if ("Sim".equals(resp) ^ ("sim".equals(resp))){
                            System.out.println("O que voce gostaria de pedir?");
                            menuOpcao = sc.nextInt();}
                            break;
                        case 2:
                            System.out.println("Quantos paes na chapa voce gostaria de pedir?");
                            qntCompra = sc.nextInt();
                            pedido = pedido + (2.5 * qntCompra);
                            System.out.println("Gostaria de pedir algo a mais? \n [Sim] \n [Nao] ");
                            resp = sc.next();
                            if ("Sim".equals(resp) ^ ("sim".equals(resp))){
                            System.out.println("O que voce gostaria de pedir?");
                            menuOpcao = sc.nextInt();
                            }
                            break;
                        case 3:
                            System.out.println("Quantos achocolatados voce gostaria de pedir?");
                            qntCompra = sc.nextInt();
                            pedido = pedido + (5.0 * qntCompra);
                            System.out.println("Gostaria de pedir algo a mais? \n [Sim] \n [Nao] ");
                            resp = sc.next();
                            if ("Sim".equals(resp) ^ ("sim".equals(resp))){
                            System.out.println("O que voce gostaria de pedir?");
                            menuOpcao = sc.nextInt();}
                            break;
                        case 4: 
                            System.out.println("Quantos mistos quentes voce gostaria de pedir?");
                            qntCompra = sc.nextInt();
                            pedido = pedido + (3.5 * qntCompra);
                            System.out.println("Gostaria de pedir algo a mais? \n [Sim] \n [Nao] ");
                            resp = sc.next();
                            if ("Sim".equals(resp) ^ ("sim".equals(resp))){
                            System.out.println("O que voce gostaria de pedir?");
                            menuOpcao = sc.nextInt();}
                            break;
                        case 5:
                            System.out.println("Quantos paes de queijo voce gostaria de pedir?");
                            qntCompra = sc.nextInt();
                            pedido = pedido + (2.0 * qntCompra);
                            System.out.println("Gostaria de pedir algo a mais? \n [Sim] \n [Nao] ");                          
                            resp = sc.next();
                            if ("Sim".equals(resp) ^ ("sim".equals(resp))){
                            System.out.println("O que voce gostaria de pedir?");
                            menuOpcao = sc.nextInt();}
                            break;
                        default:
                            System.out.println("Opcao invalida - Digite uma opcao em nosso cardapio");
                            resp = "Nao";
                            break;
                 
                
 }
               }while ("Sim".equals(resp) ^ ("sim".equals(resp)));
                
                if (menuOpcao <= 5 ^ menuOpcao <1){
                System.out.println("O pedido deu: R$" + pedido);}
                System.out.println("\nVoce gostaria de fazer outro pedido? \n [Sim] \n [Nao]");
                pedidoOutro = sc.next();
                
        }while ("Sim".equals(pedidoOutro) ^ "sim".equals(pedidoOutro));
    
         System.out.println("Muito Obrigado,volte sempre!");  
         sc.close();
    }
    
}
    
    

