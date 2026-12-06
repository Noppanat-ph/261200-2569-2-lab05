public interface Characters {
    String getName();
    String getTeam();
    int getLevel();
    int getHP();
    void attack(Characters target);
    void equip();
}
