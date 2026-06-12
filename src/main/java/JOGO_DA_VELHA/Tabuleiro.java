package JOGO_DA_VELHA;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Tabuleiro {
    Scanner sc = new Scanner(System.in);
    Character tabuleiro[][] = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };


    char X = 'X';
    char O = 'O';
    char Simbolo = ' ';
    char Jogador = X;
    boolean jogo = true;


    public Tabuleiro() {
    }


    public void iniciarJogo() {


        System.out.println("O tabuleiro está vazio!");
        tabuleiroprint(tabuleiro);
        while (jogo) {


            System.out.println("Jogador " + Jogador + " : ");

            System.out.print("LINE: ");
            int linha = sc.nextInt();
            System.out.print("COLUMN: ");
            int coluna = sc.nextInt();

            if (linha < 0 || linha >= tabuleiro.length ||
                    coluna < 0 || coluna >= tabuleiro.length) {
                System.out.println("posição invalida!");
                continue;
            }

            if (tabuleiro[linha][coluna] == ' ') {
                tabuleiro[linha][coluna] = Jogador;
            } else {
                System.out.println("Esse espaço já está sendo usado!");
                continue;
            }
            tabuleiroprint(tabuleiro);


            Vitoria(Jogador);
            verificacaoDeEmpate();
            Jogador = (Jogador == X) ? O : X;
        }
    }


    public void tabuleiroprint(Character[][] tabuleiro) {
        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[i].length; j++) {

                System.out.print(tabuleiro[i][j] + "|");

            }
            System.out.println();
            if (i < tabuleiro.length - 1) {
                System.out.println("-------");
            }
        }
    }


    public void verificacaoDeEmpate() {

        for (Character z[] : tabuleiro) {
            for (Character j : z) {
                if (j == Simbolo) {
                    return;
                }
            }
        }
        System.out.println("Empate");
        jogo = false;
    }

    public void Vitoria(char Jogador) {
        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[i].length; j++) {
                if (tabuleiro[i][0] == Jogador && tabuleiro[i][1] == Jogador && tabuleiro[i][2] == Jogador

                ) {
                    System.out.println("O jogador " + Jogador + " vence!");
                    jogo = false;
                    return;
                }
                if (tabuleiro[0][i] == Jogador && tabuleiro[1][i] == Jogador && tabuleiro[2][i] == Jogador ||
                        tabuleiro[0][0] == Jogador && tabuleiro[1][1] == Jogador && tabuleiro[2][2] == Jogador) {
                    System.out.println("O jogador " + Jogador + " vence!");
                    jogo = false;

                }


            }


        }

    }
}
