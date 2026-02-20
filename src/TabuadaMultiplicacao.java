public class TabuadaMultiplicacao implements Tabuada{

    @Override
    public void mostrarTabuada(double numero){
        double calculo;
        int multiplicador = 0;
        while (multiplicador < 10){
            calculo = numero * multiplicador;
            multiplicador++;

            System.out.println(numero + " X " + multiplicador + " = " + calculo);
        }
    }

}
