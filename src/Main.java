import model.GameCharacter;
import model.Mage;
import model.Warrior;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Warrior hưng = new Warrior("Hưng", 500, 45, 30);
        Mage trang = new Mage("Trang", 400, 60, 150);
        GameCharacter hoàn = new GameCharacter("Hoàn ngu ngốc", 150, 30) {
            @Override
            public void attack(GameCharacter target) {
                target.takeDamage(10);
                System.out.println("[Quái vật] Goblin tấn công!");
                System.out.printf("Goblin tấn công %s gây 10 sát thương!\n", target.getName());
            }
        };

        List<GameCharacter> characters = new ArrayList<>();
        characters.add(hưng);
        characters.add(trang);
        characters.add(hoàn);

        int round = 1;
        while (characters.size() > 1) {
            int randomIndex1 = (int) (Math.random() * characters.size());
            int randomIndex2 = (int) (Math.random() * characters.size());
            if (randomIndex1 == randomIndex2) continue;

            GameCharacter attacker = characters.get(randomIndex1);
            GameCharacter target = characters.get(randomIndex2);

            int randomSkill = (int) (Math.random() * 2);

            System.out.println("===== Lượt " + round + " =====");
            System.out.printf("Người tấn công: %s | Mục tiêu: %s\n", attacker.getName(), target.getName());

            if (randomSkill == 0) {
                System.out.println("Kỹ năng: Đòn đánh thường");
                attacker.attack(target);
            } else {
                System.out.println("Kỹ năng: Ultimate");
                if (attacker instanceof Mage mage) {
                    mage.useUltimate(target);
                } else if (attacker instanceof Warrior warrior) {
                    warrior.useUltimate(target);
                } else {
                    attacker.attack(target);
                }
            }

            if (target.getHp() <= 0) {
                System.out.printf("%s đã chết và bị loại khỏi đấu trường!\n", target.getName());
                characters.remove(randomIndex2);
            }

            matchStatistics(characters);
            round++;
        }
        System.out.printf("Trận đấu kết thúc! Người sống sót cuối cùng là %s\n", characters.get(0).getName());
    }

    static void matchStatistics(List<GameCharacter> characters){
        System.out.println("=== Thông số hiện tại ===");
        for (GameCharacter character : characters){
            character.displayInfo();
        }
        System.out.println("========================= \n");
    }
}