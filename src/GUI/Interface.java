package GUI;

import javax.swing.*;
import java.awt.*;

import static java.awt.Color.black;
import static java.awt.Color.red;

public class Interface extends JFrame {

    JLabel titulo, rotulo1, rotulo2, rotulo3, rotulo4, rotulo5, rotulo6, rotulo7;
    JTextField texto1,texto2, texto3, texto4, texto5, texto6, texto7;

    public Interface() {

        Container tela = getContentPane();
        setLayout(null);
        titulo = new JLabel("Cadastro de Cliente");
        rotulo1 = new JLabel("Nome");
        rotulo2 = new JLabel("CPF");
        rotulo3 = new JLabel("RG");
        rotulo4 = new JLabel("Endereço");
        rotulo5 = new JLabel("Cidade");
        rotulo6 = new JLabel("Estado");
        rotulo7 = new JLabel("CEP");
        texto1 = new JTextField(50);
        texto2 = new JTextField(50);
        texto3 = new JTextField(50);
        texto4 = new JTextField(50);
        texto5 = new JTextField(50);
        texto6 = new JTextField(50);
        texto7 = new JTextField(50);

        titulo.setBounds(120, 10, 170, 20);
        titulo.setForeground(red);
        titulo.setFont(new Font("Arial", 0, 17));

        rotulo1.setBounds(50, 35, 100, 11);
        rotulo1.setForeground(black);
        rotulo1.setFont(new Font("Arial", 0, 11));
        texto1.setBounds(50, 50, 250, 20);

        rotulo2.setBounds(50, 75, 100, 11);
        rotulo2.setForeground(black);
        rotulo2.setFont(new Font("Arial", 0, 11));
        texto2.setBounds(50, 90, 120, 20);

        rotulo3.setBounds(50, 115, 100, 11);
        rotulo3.setForeground(black);
        rotulo3.setFont(new Font("Arial", 0, 11));
        texto3.setBounds(50, 130, 110, 20);

        rotulo4.setBounds(50, 155, 100, 11);
        rotulo4.setForeground(black);
        rotulo4.setFont(new Font("Arial", 0, 11));
        texto4.setBounds(50, 170, 250, 20);

        rotulo5.setBounds(50, 195, 100, 11);
        rotulo5.setForeground(black);
        rotulo5.setFont(new Font("Arial", 0, 11));
        texto5.setBounds(50, 210, 230, 20);

        rotulo6.setBounds(50, 235, 100, 11);
        rotulo6.setForeground(black);
        rotulo6.setFont(new Font("Arial", 0, 11));
        texto6.setBounds(50, 250, 170, 20);

        rotulo7.setBounds(50, 275, 100, 11);
        rotulo7.setForeground(black);
        rotulo7.setFont(new Font("Arial", 0, 11));
        texto7.setBounds(50, 290, 110, 20);

        tela.add(titulo);
        tela.add(rotulo1);
        tela.add(rotulo2);
        tela.add(rotulo3);
        tela.add(rotulo4);
        tela.add(rotulo5);
        tela.add(rotulo6);
        tela.add(rotulo7);
        tela.add(texto1);
        tela.add(texto2);
        tela.add(texto3);
        tela.add(texto4);
        tela.add(texto5);
        tela.add(texto6);
        tela.add(texto7);
        tela.getColorModel();
        setSize(420, 410);
        setVisible(true);
        setLocationRelativeTo(null);

    }

    public static void main(String[] args) {

        Interface app = new Interface();
        app.getContentPane().setBackground(new Color(212, 208, 200));
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}