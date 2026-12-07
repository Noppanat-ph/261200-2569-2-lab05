public class BaseArmor extends BaseAccessories implements Armor {
    private static final int baseDef = 10;
    private static final int baseHpBonus = 13;

    public BaseArmor(String name, String rarity) {
        super(name, rarity);
    }

    @Override
    public double increaseDefense() {
        return baseDef * multiplier;
    }

    @Override
    public double hpBonus() {
        return baseHpBonus * multiplier;
    }

    @Override
    public void onEquip(Characters character) {
        character.addStats(hpBonus(), 0, increaseDefense());
    }

    @Override
    public void onUnequip(Characters character) {
        character.addStats(-hpBonus(), 0, -increaseDefense());
    }
}
