import model.GameCharacter;
import model.Mage;
import model.Warrior;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Warrior hưng = new Warrior("Hưng",500,45,30);
        Mage trang = new Mage("Trang",400,60,150);
        GameCharacter hoàn = new GameCharacter("Hoàn ngu ngốc",150,30) {
            @Override
            public void attack(GameCharacter target){
                target.takeDamage(10);
                System.out.println("[Quái vật] Goblin tấn công!");
                System.out.printf("-> Goblin cắn trộm %s gây 10 sát thương!\n",target.getName());
            }
        };

        GameCharacter[] characters = new GameCharacter[GameCharacter.count];
        characters[0] = hưng;
        characters[1] = trang;
        characters[2] = hoàn;

        System.out.println("=== ARENA OF HEROES ===");
        System.out.printf("Đã khởi tạo %d nhân vật tham gia đấu trường!\n",GameCharacter.count);
        System.out.println("============ Các giá trị trước trận đấu ===========");
        matchStatistics(characters);

        hưng.attack(hoàn);
        trang.useUltimate(hưng);
        hoàn.attack(trang);

        System.out.println("============ Các giá trị sau trận đấu =============");
        matchStatistics(characters);

    }

    static void matchStatistics(GameCharacter[] charaters){
        for (GameCharacter character : charaters){
            character.displayInfo();
        }
        System.out.println("==============================================");
    }
}