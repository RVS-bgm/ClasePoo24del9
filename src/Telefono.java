public class Telefono {

    private String marca;
    private  String modelo;
    private String almacenamiento;
    private String sistemaOperativo;
    private String camara;
    private int precio;

    public Telefono(String marca, String modelo, String almacenamiento, String sistemaOperativo, String camara, int precio){
        this.marca = marca;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
        this.sistemaOperativo = sistemaOperativo;
        this.camara = camara;
        this.precio = precio;
    }

    public Telefono() {
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getCamara() {
        return camara;
    }

    public void setCamara(String camara) {
        this.camara = camara;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }


    public void mostrarDatos(){
        System.out.println("Marca: "+ this.marca +
                "\n Modelo: "+ this.modelo +
                "\n Almacenamiento: "+ this.almacenamiento+
                "\n Sistema Operatico: "+ this.sistemaOperativo+
                "\n Cámara: "+ this.camara +
                "\n Precio: "+ this.precio);
    }






}
