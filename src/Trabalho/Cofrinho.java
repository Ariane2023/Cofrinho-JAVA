package Trabalho;

import java.util.ArrayList; /**/

/*Lista todas as moedas e faz o controle das operações*/
public class Cofrinho {
    private ArrayList<Moeda> listaMoedas = new ArrayList<>(); /* armazena moedas*/

    public void adicionar(Moeda moeda) {
        listaMoedas.add(moeda);/*adiciona moeda*/
    }

    public void remover(Moeda moeda) {
        listaMoedas.remove(moeda);/*remove a moeda*/
    }
    /*Lista as moedad do cofre*/
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!"); 
        } else {
            for (Moeda m : listaMoedas) {
                m.info();
            }
        }
    }

    public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter(); /*soma todas as moedas*/
        }
        return total;
    }
}

