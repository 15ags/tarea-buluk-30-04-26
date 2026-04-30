public class Player extends Entity {

    private Integer expLvl;

    public Player(String nombre, Integer salud, Integer expLvl) {
        super(nombre, salud);
        this.expLvl = expLvl;
    }

    public void setExpLvl(Integer expLvl) {
        this.expLvl = expLvl;
    }

    public Integer getExpLvl() {
        return expLvl;
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("ExpLvl: " + expLvl);
    }
}
