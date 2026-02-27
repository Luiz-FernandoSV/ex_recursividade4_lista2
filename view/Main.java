package view;

import javax.swing.*;
import controller.*;

public class Main{
    public static void main(String args[]){
        Controller controller = new Controller();

        int numero = Integer.parseInt(JOptionPane.showInputDialog("Insira um numero ímpar: "));
        if(numero % 2 == 0){
            System.out.println("O Numero deve ser impar!");
            return;
        }

        int res = controller.fatorialDuplo(numero);
        System.out.println("Resultado: "+res);
    }
}