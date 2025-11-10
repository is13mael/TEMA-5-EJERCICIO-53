public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la altura: ");
        int altura = Integer.parseInt(System.console().readLine());
        try {
            for (int i = 0; i < altura; i++) {
                for (int j = 0; j < altura - i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } catch (NumberFormatException e) {
            System.out.println("Número mal introducido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}