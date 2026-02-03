
package CalculadoraAvan;

public class CalculadoraAvanzada {
    private float num1;
    private float num2;
    public CalculadoraAvanzada(float num1, float num2){
            this.num1 = num1;
            this.num2 = num2;
    }

    public double potencia() {
        return Math.pow(num1, num2);
    }

    public double opuesto1() {
        return -num1;
    }
    public double opuesto2() {
        return -num2;
    }

    public long factorial1() {
        if (num1 < 0) {
            throw new IllegalArgumentException("El factorial no existe para negativos");
        }

        long resultado = 1;
        for (int i = 2; i <= num1; i++) {
            resultado *= i;
        }
        return resultado;
    }
        public long factorial2() {
        if (num2 < 0) {
            throw new IllegalArgumentException("El factorial no existe para negativos");
        }

        long resultado = 1;
        for (int i = 2; i <= num2; i++) {
            resultado *= i;
        }
        return resultado;
    }
}