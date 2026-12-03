public class Hero {
	
	private String name;
	private int Hp, maxHp, power;
	private static int heroCount = 0;
	
	public Hero(String name, int maxHp, int power) {
		this.name = name;
		Hp = maxHp;
		this.maxHp = maxHp;
		this.power = power;
		heroCount++;
	}
	
	public String getName() {
		return name;
	}
	public int getHp() {
		return Hp;
	}
	public int getPower() {
		return power;
	}
	public static int getHeroCount() {
		return heroCount;
	}
	public boolean isDefeated() {
		return Hp == 0;
	}
	public void takeDamage(int amount) {
		if (amount > Hp) {
			Hp = 0;
		} else { 
			Hp -= amount;
	}
}
	public void heal(int amount) {
	if (!isDefeated()) {
		if (Hp + amount > maxHp) {
			Hp = maxHp;
		} else {
			Hp += amount;
	}
	}
}
	public boolean attack(Hero target) {
		if (this == target) {
			return false;
		}
		if (this.isDefeated()) {
			return false;
		} 
		if (this.isDefeated()) { 
			return false;
		} else {
			target.takeDamage(power);
			return true;
		}
	}
	public String toString() {
		if (this.getHp() > 0) {
			return this.getName() + " [HP " + this.getHp() + "/" + maxHp + "]";
	} else {
		return this.getName() + " [DEFEATED]";
}
}
}
