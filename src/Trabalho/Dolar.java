package Trabalho;

public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Dólar - " + valor);
    }

    @Override
    public double converter() {
    	/* convert o valor/real*/
        return valor * 5.60; 
    }
}

