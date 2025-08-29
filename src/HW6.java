enum WeaponType {
    COLD_WEAPON,
    FIREARMS,
    LASER
}

class Weapon {
    private WeaponType type;
    private String name;

    public WeaponType getType() {
        return type;
    }

    public void setType(WeaponType t) {
        type = t;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }
}

class GameEntity {
    private int health;
    private int damage;

    public int getHealth() {
        return health;
    }

    public void setHealth(int h) {
        health = h;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int d) {
        damage = d;
    }
}

class Boss extends GameEntity {
    private Weapon weapon;

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon w) {
        weapon = w;
    }

    public String printInfo() {
        return "Boss: hp=" + getHealth() + ", dmg=" + getDamage() + ", weapon=" + weapon.getName() + " " + weapon.getType();
    }
}

class Skeleton extends Boss {
    private int arrows;

    public int getArrows() {
        return arrows;
    }

    public void setArrows(int a) {
        arrows = a;
    }

    @Override
    public String printInfo() {
        return "Skeleton: hp=" + getHealth() + ", dmg=" + getDamage() + ", weapon=" + getWeapon().getName() + " " + getWeapon().getType() + ", arrows=" + arrows;
    }
}

public class HW6 {
    public static void main(String[] args) {
        Boss boss = new Boss();
        boss.setHealth(800);
        boss.setDamage(70);
        Weapon bossW = new Weapon();
        bossW.setName("Меч");
        bossW.setType(WeaponType.COLD_WEAPON);
        boss.setWeapon(bossW);
        System.out.println(boss.printInfo());

        Skeleton sk1 = new Skeleton();
        sk1.setHealth(200);
        sk1.setDamage(30);
        Weapon w1 = new Weapon();
        w1.setName("Арбалет");
        w1.setType(WeaponType.FIREARMS);
        sk1.setWeapon(w1);
        sk1.setArrows(40);
        System.out.println(sk1.printInfo());

        Skeleton sk2 = new Skeleton();
        sk2.setHealth(250);
        sk2.setDamage(35);
        Weapon w2 = new Weapon();
        w2.setName("Лазерный арбалет");
        w2.setType(WeaponType.LASER);
        sk2.setWeapon(w2);
        sk2.setArrows(60);
        System.out.println(sk2.printInfo());
    }
}
