package Trabalho;

public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Euro - " + valor);
    }

    @Override
    public double converter() {
    	/* convert o valor/real */
        return valor * 6.10; 
    }
}

