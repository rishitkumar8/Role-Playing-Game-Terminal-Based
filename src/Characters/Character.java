package Characters;

import Characters.*;
import items.*;

public abstract class Character {
	public String name;
	public int health;
	public int position;
	public Weapon weapon;

	 public Character(String name, int health, Weapon weapon, int position) {
	     this.name = name;
	     this.health = health;
	     this.position = position;
	     this.weapon = weapon;
	 }

	 public abstract void move();
	 public abstract void interact(Character target);

	 public String getName() { return name; }
	 public int getHealth() { return health; }
	 public boolean isAlive() { return health > 0; }

	 public void takeDamage(int amount) {
	     health -= amount;
	     System.out.println(name + " takes " + amount + " damage. Health: " + health);
	 }
	 
	 public int getPosition() {
		    return position;
		}

	
	}