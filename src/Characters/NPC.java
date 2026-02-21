package Characters;

import Characters.*;
import items.*;

//NPC Class
public class NPC extends Character {
 public NPC(String name, int position, Weapon weapon) {
     super(name, 100, weapon, position);
 }

 @Override
 public void move() {}
 @Override
 public void interact(Character target) {}

 public Weapon giveWeapon() {
     System.out.println(name + " gives you a " + weapon.getName());
     return weapon;
 }
}