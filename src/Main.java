//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello everynyan");

        Telefono telefono1 = new Telefono("Samsung", "Galaxy A56", "256GB", "Android", "Estandar 50MP", 299_990);


        telefono1.mostrarDatos();
        Telefono telefono2 = new Telefono();


        System.out.println(telefono1.getMarca());
        System.out.println(telefono1.getPrecio());
        telefono1.setPrecio(259990);
        System.out.println("Precio actualizado " + telefono1.getPrecio());

        /* esto solo es funcional si los atributos son publicos
        telefono1.marca = "Samsung";
        telefono1.modelo = "Galaxy A56";
        telefono1.camara = "Estandar 50MP";
        telefono1.almacenamiento = "256 GB";
        telefono1.precio = 299_990;

        System.out.println(telefono1.marca);

  */

        Telefono telefono3 = new Telefono("Nokia", "Nokia 1800", "64GB", "Android", "no", 30_282);


    }
}

