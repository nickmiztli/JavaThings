import java.util.Scanner;
import java.util.InputMismatchException;
public class Tienda {
    public static String solicitarNombre(Scanner scanner) {
        while (true) {
            try {
                System.out.println("Ingrese un nombre para el producto");
                String nombre = scanner.nextLine();
                if (nombre.trim().isEmpty()){
                    System.out.println("No puedes crear un nombre vacio");
                    continue;
                }
                while (true) {
                    try {

                        System.out.println("\"" + nombre.trim() +"\"" + " \nConfirmar nombre?[y/n]");
                        String confirmacion = scanner.nextLine();
                        if (confirmacion.equalsIgnoreCase("yes") || confirmacion.equalsIgnoreCase("y")) {
                            System.out.println("Confirmado");
                            return nombre.trim();
                        }else if(confirmacion.equalsIgnoreCase("no") || confirmacion.equalsIgnoreCase("n")){
                            break;
                        }else {
                            System.out.println("Vuelva a intentarlo");
                        }


                    } catch (Exception e) {
                        System.out.println("Dato no valido");
                        scanner.nextLine();                      
                    }
                }
            }catch(Exception e) {
                System.out.println("Dato no valido");
                scanner.nextLine();
            }
        }
        
    }

    public static int solicitarPrecio(Scanner scanner) {
        while (true) {
            
            try {
                System.out.println("Ingrese el precio");
                int precio = scanner.nextInt();
                scanner.nextLine();
                if (precio <= 0) {
                    System.out.println("No puedes seleccionar un precio inferior a $0");
                }else {
                    while (true) {
                        System.out.println("\"" + precio + "\"" + "Quiere confirmar ese precio? [Y/N]");
                        String confirmacion = scanner.nextLine();
                        if (confirmacion.equalsIgnoreCase("yes") || confirmacion.equalsIgnoreCase("y")) {
                            System.out.println("Confirmado");
                            return precio;
                        }else if (confirmacion.equalsIgnoreCase("no") || confirmacion.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                }
                
            } catch (InputMismatchException e) {
                System.out.println("Solo ingresa letras");
                scanner.nextLine(); 
            }

        }
    }

    public static String solicitarUbicacion(Scanner scanner) {
        while (true){
            String ubicacion = "";
            
            System.out.println("Ingrese la ubicacion del objeto [A/0]");
            ubicacion = scanner.nextLine().trim();
            if (ubicacion.isEmpty()) {
                System.out.println("No puedes ingresar algo vacío");
                continue;
            }else if (ubicacion.length() != 2) {
                System.out.println("Debes ingresar 2 caracteres");
                continue;
            }
            char caracter1 = ubicacion.trim().toLowerCase().charAt(0);
            int caracter2 = Character.getNumericValue(ubicacion.charAt(1));

            if (caracter1 >= 'a' && caracter1 <= 'f' && caracter2 >= 1 && caracter2 <= 9 ) {
                while (true) {
                    System.out.println(ubicacion.toUpperCase()+" Quiere confirmar esta ubicacion? [Y/N]");
                    String confirmacion = scanner.nextLine().trim();
                    if (confirmacion.equalsIgnoreCase("yes") || confirmacion.equalsIgnoreCase("y")) {
                        System.out.println("confirmado!");
                        return ubicacion.trim().toUpperCase();
                    }else if(confirmacion.equalsIgnoreCase("no") || confirmacion.equalsIgnoreCase("n")){
                        break;
                    }
                    
                }
            } else if(!(caracter1 >= 'a' && caracter1 <= 'f')) {
                System.out.println("El primer caracter debe ser una letra entre a y f");
            } else if(!(caracter2 >= 1 && caracter2 <= 9)) {
                System.out.println("El segundo caracter debe ser un numero del 1 al 10");
            }


        }
    }



    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        ProductoPro p1 = new ProductoPro(solicitarPrecio(scanner), solicitarNombre(scanner), solicitarUbicacion(scanner));

        p1.getProduct();
    }
}
