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
        if (this.hp <= 0){
            this.hp = 0;
            System.out.printf("%s đã bị hạ gục ", name);
        }
    }

    public void displayInfo(){
        System.out.println("Thông tin NPC : " + "\n" + "Tên : " + this.name + "\n" + "HP : " + this.hp + "\n" + "Sức tấn công : " + this.attackPower);
    }


}
