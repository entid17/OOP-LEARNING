interface CanFly {
    void fly();
}

interface CanSwim {
    void swim();
}

interface CanFight {
    void fight();
}

public class ActionCharacter {
    public void fight() {
        System.out.println("Đấm bốc");
    }
}

class Hero extends ActionCharacter implements CanFly, CanSwim, CanFight {

    public void fly() {
        System.out.println("Hero is flying");
    }

    public void swim() {
        System.out.println("Hero is swimming");
    }

}

class SuperHero {
    public static void main(String[] args) {
        Hero hero = new Hero();

        CanSwim swimmer = hero;
        swimmer.swim();

        CanFight fighter = hero;
        fighter.fight();
    }
}