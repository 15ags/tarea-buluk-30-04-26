public class Zombie extends Entity {

    private Integer damage;

    public Zombie(String nombre, Integer salud, Integer damage) {
        super(nombre, salud);
        this.damage = damage;
    }

    public void setDamage(Integer damage) {
        this.damage = damage;
    }

    public Integer getDamage() {
        return damage;
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Damage: " + damage);
    }
}
