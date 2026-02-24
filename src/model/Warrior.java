package model;

import service.ISkill;

public class Warrior extends GameCharacter implements ISkill {
    private int armor;
    private double limitHp;
    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
        this.limitHp = super.getHp() * 0.1;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        target.takeDamage(super.getAttackPower());

        System.out.printf("[Chiến binh] : %s đã tấn công nhân vật %s \n",super.getName(), target.getName());
        System.out.printf("Nhân vật %s bị mất %d máu còn lại %d HP \n", target.getName(),super.getAttackPower(),target.getHp());
    }

    @Override
    public void useUltimate(GameCharacter target) {
        if (this.getHp() <= limitHp){
            System.out.println("Lượng máu hiện tại không đủ để sử dụng 'Đấm ngàn cân'\n");
        }else {
            target.takeDamage(super.getAttackPower() * 2);
            target.setHp((int) (super.getHp() * 0.9));
            System.out.printf("[Chiến binh] %s sử dụng 'Đấm ngàn cân' lên %s!\n",super.getName(),target.getName());
            System.out.printf("[Chiến binh] %s tốn 10 máu, %s mất %d\n",this.getName(),target.getName(),super.getAttackPower() * 2);
        }
    }

    public void takeDamage(int amount) {
        if(this.armor >= amount){
            this.armor -= amount;
        }else{
            int damage = amount - this.armor;
            this.armor = 0;
            super.takeDamage(damage);
        }
    }


    @Override
    public void displayInfo(){
        System.out.printf("%-10s Name : %-15s | Sức tấn công %-5d | Máu : %-5d | Giáp %-5d \n","[Chiến binh]",this.getName(),this.getAttackPower(),this.getHp(),this.getArmor());
    }
}
