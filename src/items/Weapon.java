package items;

import java.util.Random;

//Weapon Class (Composition)
public class Weapon {
	public String name;
	public int minDamage, maxDamage;

public Weapon(String name, int minDamage, int maxDamage) {
   this.name = name;
   this.minDamage = minDamage;
   this.maxDamage = maxDamage;
}

public int getDamage() {
   return new Random().nextInt(maxDamage - minDamage + 1) + minDamage;
}

public String getName() { return name; }
}
