public class Palotes {
    public static String convierteEnPalotes(int n){
        String num = String.valueOf(n);
        StringBuilder resultado = new StringBuilder();

        for(int i = 0; i < num.length(); i++){
            int digito = num.charAt(i) - '0';

            //Añadir palotes al dígito
            for(int j = 0; j < digito; j++){
                resultado.append("|");
            }

            //Añadimos separadores en caso de que no sea el ultimo digito
            if (i < num.length() - 1) {
                resultado.append(" - ");
            }
        }

        return resultado.toString();
    }
}
