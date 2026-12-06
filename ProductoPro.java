public class ProductoPro {
        private int precio;
        private String nombre;
        private String ubicacion;

        public ProductoPro(int precio, String nombre, String ubicacion) {
                if (precio <= 0) {
                        this.precio = 1;
                }else {
                        this.precio = precio;
                }

                if (nombre == null || nombre.trim().isEmpty()) {
                        this.nombre = "Sin Nombre";
                }else{
                        this.nombre = nombre.trim();
                }
                if (ubicacion == null || ubicacion.trim().isEmpty()) {
                        this.ubicacion = "Sin ubicacion";
                }else{
                        this.ubicacion = ubicacion;
                }
        }

        public int getPrecio() {
                return precio;
        }
        public String getNombre() {
                return nombre;
        }
        public String getUbicacion() {
                return ubicacion;
        }


        public void getProduct() {
                System.out.println("Nombre del producto: " + nombre);
                System.out.println("Precio del producto: " + precio);
                System.out.println("Ubicacion del producto " + ubicacion);
        }
}
