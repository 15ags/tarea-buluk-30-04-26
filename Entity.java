public class Entity {

    private String nombre;
    private Integer salud;

    public Entity(String nombre, Integer salud) {
        this.nombre = nombre;
        this.salud = salud;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setSalud(Integer salud) {
        this.salud = salud;
    }

    public Integer getSalud() {
        return salud;
    }

    public void getInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salud: " + salud);
    }
}
