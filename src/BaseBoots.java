public class BaseBoots extends BaseAccessories implements Boots {
    private static final int baseDmg = 12;
    private static final int baseDef = 5;

    public BaseBoots(String name, String rarity) {
        super(name, rarity);
    }

    @Override
    public double increaseDamage() {
        return baseDmg * multiplier;
    }

    @Override
    public double increaseDefense() {
        return baseDef * multiplier;
    }

    @Override
    public void onEquip(Characters character) {
        character.addStats(0, increaseDamage(), increaseDefense());
    }

    @Override
    public void onUnequip(Characters character) {
        character.addStats(0, -increaseDamage(), -increaseDefense());
    }
}
