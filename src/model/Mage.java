package model;

import service.ISkill;

public class Mage extends GameCharacter implements ISkill {
    private int mana;
    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {
        if (this.mana >= 5){
            target.takeDamage(this.getAttackPower());
            this.mana -= 5;
        }else {
            target.takeDamage(this.getAttackPower() / 2);
        }

        System.out.printf("[Pháp sư] %s tấn công %s \n",this.getName(),target.getName());
    }

    @Override
    public void useUltimate(GameCharacter target) {
        if (this.mana < 50){
            System.out.printf("Không đủ năng lượng để sử dụng chiêu 'Hỏa cầu ' \n");
        }else {
            this.mana -= 50;
            System.out.printf("[Pháp sư] %s sử dụng 'Hỏa cầu' lên %s!\n",this.getName(),target.getName());
            System.out.printf("[Pháp sư] %s tốn 50 mana, %s mất %d máu\n",this.getName(),target.getName(),this.getAttackPower() * 2);
            target.takeDamage(super.getAttackPower() * 2);
        }
    }

    @Override
    public void displayInfo(){
        System.out.printf("%-12s Name : %-15s | Sức tấn công %-5d | Máu : %-5d | Mana %-5d \n","[Pháp sư]",this.getName(),this.getAttackPower(),this.getHp(),this.getMana());
    }
}
