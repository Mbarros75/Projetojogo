package com.cdl.jogo;
import javax.swing.JFrame; // Importa a classe JFrame para criar a janela

public class janela extends JFrame { // A classe janela herda de JFrame
    public janela() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Define a operação de fechamento da janela , quando clica bo botao de fechae a janela
        setSize(640,800); // Define o tamanho da janela largura e altura
        setVisible(true);


    }
    
public static void main(String[] args) {
    new janela(); // Cria uma nova instância da classe janela, o que exibe a janela
}
}
