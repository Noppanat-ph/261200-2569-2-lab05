public interface Accessories {
    String getName();

    String rarity();

    int levelRequirement();

    boolean isEquipped();

    void setEquipped(boolean status);

    boolean canEquip(Characters character);

    void onEquip(Characters character);

    void onUnequip(Characters character);
}
