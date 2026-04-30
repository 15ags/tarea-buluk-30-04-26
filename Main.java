public class Main {

    public static void main(String[] args) {
        Player esteban = new Player("Esteban", 10, 9999999);
        Zombie jeff = new Zombie("Jeff", 6, 5);

        esteban.getInfo();
        jeff.getInfo();
        esteban.setSalud(esteban.getSalud() - jeff.getDamage());
        System.out.println(
            esteban.getNombre() +
                " ha sido atacado por " +
                jeff.getNombre() +
                "."
        );
        esteban.getInfo();
    }
}
