public class Lab05 {
    public static void main(String[] args) {
        Fighter steve = new BaseFighter("Steve", "good", 1);
        Mage alex = new BaseMage("Alex", "good", 2);

        Fighter zombie = new BaseFighter("Zombie", "bad", 3);
        Mage witch = new BaseMage("Witch", "bad", 4);

        IO.println("Status เริ่มต้น");
        IO.println("------------------------------------------------------------");
        steve.showStatus();
        alex.showStatus();

        zombie.showStatus();
        witch.showStatus();

        IO.println("Fighter โจมตีกัน");
        IO.println("------------------------------------------------------------");
        steve.attack(zombie);
        zombie.block();
        steve.heavyAttack(zombie);
        zombie.block();
        steve.attack(zombie);
        IO.println("");

        IO.println("Mage โจมตีใส่กัน");
        IO.println("------------------------------------------------------------");
        alex.spell(witch);
        witch.heal(witch);
        alex.decreaseDefense(witch);
        alex.attack(witch);
        IO.println("");

        IO.println("2 อาชีพตีกัน");
        IO.println("------------------------------------------------------------");
        zombie.block();
        alex.spell(zombie);
        alex.spell(steve);
        steve.heavyAttack(alex);
        zombie.heavyAttack(steve);
        IO.println("");

        Ring woodRing = new BaseRing("WoodRing", "Common");
        Ring ironRing = new BaseRing("IronRing", "rare");

        Boots leatherBoots = new BaseBoots("LeatherBoots", "COMMON");
        Boots diamondBoots = new BaseBoots("DiamondBoots", "Legendary");

        Armor ironArmor = new BaseArmor("ironArmor", "rare");
        Armor enchantedArmor = new BaseArmor("EnchantedArmor", "legendary");

        IO.println("สวมใส่อุปกรณ์");
        IO.println("------------------------------------------------------------");
        IO.println(woodRing.getName() + " ต้องการ Level " + woodRing.levelRequirement() + " เพื่อสวมใส่");
        IO.println(ironArmor.getName() + " ต้องการ Level " + ironArmor.levelRequirement() + " เพื่อสวมใส่");
        IO.println(diamondBoots.getName() + " ต้องการ Level " + diamondBoots.levelRequirement() + " เพื่อสวมใส่");
        steve.equip(woodRing);
        alex.equip(woodRing);
        alex.equip(ironRing);
        steve.equip(leatherBoots);
        zombie.equip(diamondBoots);
        witch.equip(ironArmor);
        alex.equip(enchantedArmor);
        alex.equip(leatherBoots);
        IO.println("");
        steve.showStatus();
        alex.showStatus();
        zombie.showStatus();
        witch.showStatus();
        IO.println("");

        IO.println("เพิ่มเวลและใส่ของ");
        IO.println("------------------------------------------------------------");
        zombie.levelUp();
        steve.levelUp(78);
        steve.equip(enchantedArmor);
        steve.levelUp();
        steve.equip(enchantedArmor);
        IO.println("");
        steve.showStatus();
        steve.unequip(enchantedArmor);
        steve.showStatus();
        IO.println("");

        IO.println("ใส่ของละโจมตี");
        IO.println("------------------------------------------------------------");
        steve.attack(zombie);
        zombie.attack(steve);
        zombie.levelUp();
        zombie.equip(woodRing);
        witch.heal(zombie);
        IO.println("");

        witch.levelUp(30);
        witch.equip(ironArmor);
        witch.equip(ironRing);
        steve.block();
        witch.spell(steve);
        witch.decreaseDefense(steve);
        steve.attack(alex);
        steve.showStatus();
    }
}
