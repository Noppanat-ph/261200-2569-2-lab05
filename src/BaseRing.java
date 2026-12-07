public class BaseRing extends BaseAccessories implements Ring {
    private static final int baseMagic = 10;
    private static final int baseHeal = 15;

    public BaseRing(String name, String rarity) {
        super(name, rarity);
    }

    @Override
    public double increaseMagicPower() {
        return baseMagic * multiplier;
    }

    @Override
    public double healBonus() {
        return baseHeal * multiplier;
    }

    @Override
    public boolean canEquip(Characters character) {
        return super.canEquip(character) && (character instanceof Mage);
    }

    @Override
    public void onEquip(Characters character) {
        character.addStats(0, increaseMagicPower(), 0);
    }

    @Override
    public void onUnequip(Characters character) {
        character.addStats(0, -increaseMagicPower(), 0);
    }
}
