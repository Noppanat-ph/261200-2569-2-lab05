public abstract class BaseAccessories implements Accessories {
    protected String name;
    protected String rarity;
    protected int levelReq;
    protected int multiplier;
    protected boolean equipped = false;

    public BaseAccessories(String _name, String _rarity) {
        this.name = _name;
        this.rarity = _rarity;

        if (rarity.equalsIgnoreCase("Legendary")) {
            this.levelReq = 80;
            this.multiplier = 3;
        } else if (rarity.equalsIgnoreCase("Rare")) {
            this.levelReq = 30;
            this.multiplier = 2;
        } else {
            this.rarity = "Common";
            this.levelReq = 1;
            this.multiplier = 1;
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String rarity() {
        return rarity;
    }

    @Override
    public int levelRequirement() {
        return levelReq;
    }

    @Override
    public boolean isEquipped() {
        return equipped;
    }

    @Override
    public void setEquipped(boolean status) {
        this.equipped = status;
    }

    @Override
    public boolean canEquip(Characters character) {
        return character.getLevel() >= this.levelReq;
    }
}
