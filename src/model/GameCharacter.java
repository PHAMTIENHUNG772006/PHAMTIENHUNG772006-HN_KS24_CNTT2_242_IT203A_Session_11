package model;

public abstract class GameCharacter {
    private String name;
    private int hp;
    private int attackPower;
    public static int count;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        count++;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void attack(GameCharacter target);

    public void takeDamage(int amount){
        this.hp -= amount;
    }

    public void displayInfo(){
        System.out.printf("%-12s Name : %-15s | Sức tấn công %-5d | Máu : %-5d \n","[Goblin]",this.getName(),this.getAttackPower(),this.getHp());
    }
}
