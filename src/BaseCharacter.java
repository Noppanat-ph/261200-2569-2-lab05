public abstract class BaseCharacter implements Characters {
    protected String name;
    protected String team;
    protected int level;
    protected double hp;
    protected double maxHP;
    protected double attackPower;
    protected double defense;
    protected boolean isBlocking;
    protected Ring equippedRing;
    protected Boots equippedBoots;
    protected Armor equippedArmor;
    protected double poisonDamage;

    public BaseCharacter(String _name, String _team, int _level, double _maxHP, double _attackPower, double _defense) {
        this.name = _name;
        this.team = _team;
        this.level = Math.max(1, _level);
        this.maxHP = _maxHP + (10 * (this.level - 1));
        this.hp = this.maxHP;
        this.attackPower = _attackPower + (15 * (this.level - 1));
        this.defense = _defense + (5 * (this.level - 1));
        this.isBlocking = false;
        this.equippedRing = null;
        this.equippedBoots = null;
        this.equippedArmor = null;
        this.poisonDamage = 0;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getTeam() {
        return team;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void levelUp() {
        if (!isAlive()) {
            IO.println(name + " ตายแล้ว ไม่สามารถอัปเลเวลได้");
            return;
        }
        this.level++;
        this.maxHP += 10;
        this.hp = this.maxHP; // เลือดเด้งเต็มหลอดเมื่ออัปเลเวล
        this.attackPower += 15;
        this.defense += 5;
        IO.println(name + " เลื่อนเป็น Lv." + this.level + " (HP : " + hp + ", ATK : " + attackPower + ", DEF : " + defense + ")");
    }

    @Override
    public void levelUp(int _level) {
        if (!isAlive()) {
            IO.println(name + " ตายแล้ว ไม่สามารถอัปเลเวลได้");
            return;
        }
        if (_level <= 0) {
            IO.println("ต้องใส่เลขมากกว่า 0");
            return;
        }
        this.level += _level;
        this.maxHP += 10 * _level;
        this.hp = this.maxHP; // เลือดเด้งเต็มหลอดเมื่ออัปเลเวล
        this.attackPower += 15 * _level;
        this.defense += 5 * _level;
        IO.println(name + " เลื่อนเป็น Lv." + this.level + " (HP : " + hp + ", ATK : " + attackPower + ", DEF : " + defense + ")");
    }

    @Override
    public double getHP() {
        return hp;
    }

    @Override
    public boolean isAlive() {
        return this.hp > 0;
    }

    @Override
    public void addStats(double hpBonus, double atkBonus, double defBonus) {
        if (atkBonus != 0 || defBonus != 0) {
            this.maxHP = Math.max(1, this.maxHP + hpBonus);
            this.hp = Math.min(this.maxHP, this.hp);
        } else {
            this.hp = Math.min(this.maxHP, Math.max(0, this.hp + hpBonus));
        }
        this.attackPower = Math.max(0, this.attackPower + atkBonus);
        this.defense = Math.max(0, this.defense + defBonus);
    }

    @Override
    public void equip(Accessories item) {
        if (!isAlive()) {
            IO.println(name + " ตายแล้วใส่ของไม่ได้นะ");
            return;
        }
        if (!item.canEquip(this)) {
            IO.println(name + " ไม่ผ่านเงื่อนไขในการใส่ " + item.getName());
            return;
        }
        if (item.isEquipped()) {
            IO.println(item.getName() + " ถูกสวมใส่ไปแล้ว");
            return;
        }


        if (item instanceof Ring) {
            if (this.equippedRing != null) {
                IO.println(name + " ใส่ Ring " + equippedRing.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedRing = (Ring) item;
        } else if (item instanceof Boots) {
            if (this.equippedBoots != null) {
                IO.println(name + " ใส่ Boots " + equippedBoots.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedBoots = (Boots) item;
        } else if (item instanceof Armor) {
            if (this.equippedArmor != null) {
                IO.println(name + " ใส่ Armor " + equippedArmor.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedArmor = (Armor) item;
        } else {
            IO.println("ERROR");
            return;
        }

        item.setEquipped(true);
        item.onEquip(this);
        IO.println(name + " ใส่ " + item.getName() + " ระดับความหายาก : " + item.rarity() + " สำเร็จ");
    }

    @Override
    public void unequip(Accessories item) {
        if (item == null) {
            IO.println("ERROR");
            return;
        }
        if (item == this.equippedRing) {
            this.equippedRing = null;
        } else if (item == this.equippedBoots) {
            this.equippedBoots = null;
        } else if (item == this.equippedArmor) {
            this.equippedArmor = null;
        } else {
            IO.println(name + " ไม่ได้ใส่ Item " + item.getName() + " อยู่");
            return;
        }

        item.setEquipped(false);
        item.onUnequip(this);
        IO.println(name + " ถอด " + item.getName() + " ออกสำเร็จ");
    }

    protected boolean canAttack(Characters target) {
        if (!this.isAlive()) {
            IO.println(name + " ตายแล้วไม่สามารถกระทำใด ๆ ได้");
            return false;
        }
        if (!target.isAlive()) {
            IO.println(name + " ตายแล้วไม่สามารถโจมตีใส่ได้");
            return false;
        }
        if (target == this) {
            IO.println(name + " ไม่สามารถโจมตีตัวเองได้");
            return false;
        }
        if (this.team.equals(target.getTeam())) {
            IO.println("ไม่สามารถโจมตีใส่ทีมตัวเองได้");
            return false;
        }
        return true;
    }

    protected void takeDamage(double damage) {
        if (isBlocking) {
            isBlocking = false;
            if (Math.random() < 0.5) {
                damage = 0;
                IO.println(name + " ป้องกันสำเร็จ ไม่ได้รับความเสียหายใด ๆ");
            } else {
                IO.println(name + " ป้องกันไม่สำเร็จ");
            }
        }
        applyDamage(damage);
    }

    protected void takeUnblockableDamage(double damage) {
        if (isBlocking) {
            isBlocking = false;
            IO.println(name + " โดนท่าโจมตีหนัก ทะลุการป้องกัน");
        }
        applyDamage(damage);
    }

    private void applyDamage(double damage) {
        double finalDmg = Math.max(0, damage - this.defense);
        this.hp = Math.max(0, this.hp - finalDmg);
        IO.println(name + " ได้รับความเสียหาย " + finalDmg + " (HP : " + hp + " / " + maxHP + ")");
        if (!isAlive()) {
            IO.println(name + " ตาย!!");
        }
    }

    protected void applyPoison(double dmg) {
        this.poisonDamage = dmg;
        IO.println(name + " ติดสถานะพิษ (จะเสียเลือด " + dmg + " ในเทิร์นถัดไป)");
    }

    protected void nextTurn() {
        if (this.poisonDamage > 0 && this.isAlive()) {
            this.hp = Math.max(0, this.hp - this.poisonDamage);
            IO.println(name + " เสียเลือดจากพิษ " + this.poisonDamage + " (HP : " + hp + "/" + maxHP + ")");
            this.poisonDamage = 0; // ครบ 1 เทิร์น ล้างสถานะพิษออก

            if (!isAlive()) {
                IO.println(name + " ติดพิษตาย");
            }
        }
    }

    protected void damageTo(Characters target, double damage, boolean unblockable) {
        if (target instanceof BaseCharacter) {
            BaseCharacter enemy = (BaseCharacter) target;
            if (unblockable) enemy.takeUnblockableDamage(damage);
            else enemy.takeDamage(damage);
        }
    }

    @Override
    public void showStatus() {
        IO.println("Name : " + name + " | Team : " + team + " | Level : " + level);
        IO.println("HP : " + hp + " / " + maxHP + " | Atk : " + attackPower + " | Def : " + defense);
        IO.print("Ring : " + (equippedRing != null ? equippedRing.getName() : "None"));
        IO.print(" | Boots : " + (equippedBoots != null ? equippedBoots.getName() : "None"));
        IO.println(" | Armor : " + (equippedArmor != null ? equippedArmor.getName() : "None"));
        IO.println("------------------------------------------------------------");
        IO.println("");
    }
}
