public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce un número para convertir a palotes: ");
        int n = Integer.parseInt(System.console().readLine());

        String palotes = Palotes.convierteEnPalotes(n);

        System.out.println("En palotes: " + palotes);
    }
}
