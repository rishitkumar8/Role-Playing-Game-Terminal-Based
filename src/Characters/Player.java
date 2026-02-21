package Characters;

import java.util.*;

import Abilities.*;
import items.*;

public class Player extends Character implements Attackable, Damageable {
	 public Inventory inventory;
	 public int maxHealth; 
	 public ArrayList<NPC> interactedNPCs = new ArrayList<>();

	 public Player(String name, int health, Weapon weapon) {
	     super(name, health, weapon, 0);
	     this.maxHealth = health;
	     this.inventory = new Inventory();
	 }

	 @Override
	 public void move() {
	     position += 2;
	     System.out.println(name + " moves to position " + position);
	 }

	 @Override
	 public void interact(Character target) {
	     if (target instanceof NPC && (position - target.position) <= 1) {
	         NPC npc = (NPC) target;
	         if (!interactedNPCs.contains(npc)) {
	             inventory.addWeapon(npc.giveWeapon());
	             interactedNPCs.add(npc);
	         } else {
	             System.out.println("You have already interacted with " + npc.getName());
	         }
	     } else {
	         System.out.println("NPC is too far to interact!");
	     }
	 }

	 public void attack(Character e) {
	     if (e instanceof Enemy && position-e.position<=1) {
	         int damage = weapon.getDamage();
	         
	         if (e.isAlive()) {
	        	 System.out.println(name + " attacks " + e.getName() + " with " + weapon.getName() + " for " + damage + " damage!");
		         ((Damageable) e).takeDamage(damage);
	             ((Enemy) e).attack(this);
	         } else {
	             System.out.println(e.getName() + " has been defeated!");
	             restoreHealth();
	         }
	     } else {
	         System.out.println("You must be near the enemy to attack!");
	     }
	 }

	 @Override
	 public void takeDamage(int amount) {
	     health -= amount;
	     System.out.println(name + " takes " + amount + " damage. Health: " + health);
	 }

	 public void restoreHealth() {
	     health = maxHealth;
	     System.out.println(name + " restored to full health!");
	 }

	 public Inventory getInventory() { return inventory; }
	 
	 public void setWeapon(Weapon weapon) {
		    this.weapon = weapon;
		}


	}
