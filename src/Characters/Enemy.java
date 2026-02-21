package Characters;

import Abilities.*;
import Characters.*;
import items.*;

//Enemy Class
public  class Enemy extends Character implements Attackable, Damageable {
public Enemy(String name, int health, Weapon weapon, int position) {
   super(name, health, weapon, position);   
}
 
@Override
public void attack(Character p) {
   if (position-p.position<=1) {
       int damage = weapon.getDamage();
       System.out.println(name + " attacks " + p.getName() + " for " + damage + " damage!");
       ((Damageable) p).takeDamage(damage);
   }
}

@Override
public void takeDamage(int amount) {
   health -= amount;
   System.out.println(name + " takes " + amount + " damage. Health: " + health);
}

@Override
public void move() {}

@Override
public void interact(Character target) {}
}