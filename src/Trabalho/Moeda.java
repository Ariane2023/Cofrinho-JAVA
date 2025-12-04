package Trabalho;

// Clase que define o método info e converter

public abstract class Moeda {
    double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public abstract void info(); /*Mostra informações da moeda*/

    public abstract double converter(); /*Converte o valor da moeda para o valor em real*/
}
