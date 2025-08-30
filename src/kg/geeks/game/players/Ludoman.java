package kg.geeks.game.players;

import java.util.Random;

public class Ludoman extends Hero {
    private Random random = new Random();

    public Ludoman(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.LUCKY_DICE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;

        System.out.println(this.getName() + " бросает кости: " + dice1 + " и " + dice2);

        if (dice1 == dice2) {
            int damage = dice1 * dice2;
            boss.setHealth(boss.getHealth() - damage);
            System.out.println("Совпали! " + this.getName() + " наносит " + damage + " урона Боссу. Здоровье босса: " + boss.getHealth());
        } else {
            int damage = dice1 + dice2;
            Hero target;
            do {
                target = heroes[random.nextInt(heroes.length)];
            } while (target == this || target.getHealth() <= 0); // исключаем самого Лудомана и мёртвых

            target.setHealth(target.getHealth() - damage);
            System.out.println("Не совпали! " + this.getName() + " наносит " + damage + " урона " + target.getName() + ". Здоровье " + target.getName() + ": " + target.getHealth());
        }
    }
}
