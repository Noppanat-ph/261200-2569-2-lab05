public interface Characters {
    String getName();

    String getTeam();

    int getLevel();

    void levelUp();

    void levelUp(int level);

    double getHP();

    void attack(Characters target);

    void equip(Accessories item);

    void unequip(Accessories item);

    void addStats(double hpBonus, double atkBonus, double defBonus);

    boolean isAlive();

    void showStatus();
}
