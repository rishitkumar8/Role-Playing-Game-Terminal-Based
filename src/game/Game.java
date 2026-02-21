package game;

import java.util.*;

import Abilities.*;
import Characters.*;
import items.*;

public class Game {
	 public static void main(String[] args) {
	     Scanner scanner = new Scanner(System.in);
	     Random rand = new Random();
	     
	     Player player = new Player("Hero", 100, new Weapon("Fists", 0, 10));
	     
	     Enemy[] enemies = {
	    		    new Enemy("Goblin", 50, new Weapon("Axe", 0, 10), rand.nextInt(5) + 8),
	    		    new Enemy("Orc", 100, new Weapon("Spear", 0, 20), rand.nextInt(6) + 23),
	    		    new Enemy("Troll", 150, new Weapon("Club", 0, 25), rand.nextInt(10) + 40)
	    		};
	   


	     
	     NPC[] npcs = {
	         new NPC("NPC1", rand.nextInt(4) + 18 , new Weapon("Pistol", 10, 15)),
	         new NPC("NPC2", rand.nextInt(4) + 32, new Weapon("Sword", 10, 25))
	     };
	     
	     while (player.getHealth() > 0 && player.position < 50) {
	         boolean nearEnemy = Arrays.stream(enemies).anyMatch(e-> (e.position-(player.position)<=1 && e.isAlive()));
	         boolean nearNPC = Arrays.stream(npcs).anyMatch(n ->(n.position-(player.position)<=1));
	         
	         System.out.println(nearNPC ? "\nYou are near an NPC! You can interact." : "\nNo NPC to interact!");
	         System.out.println(nearEnemy ? "You are near an Enemy Be ready to attack" : "No enemy near by. Be cautious");
	         
	         System.out.println("1.Move");
	         System.out.println("2.Attack");
	         System.out.println("3.Talk");
	         System.out.println("4.Inventory");
	         System.out.println("5.Equip Weapon");
	         System.out.println("6.Exit");
	         
	         try {
	        	    int choice = scanner.nextInt();
	        	    switch (choice) {
	        	     case 1 -> handleMove(player, nearEnemy);
		   	         case 2 -> handleAttack(player, enemies);
		   	         case 3 -> handleInteract(player, npcs);
		   	         case 4 -> player.getInventory().showInventory();
		   	         case 5 -> handleEquipWeapon(player, scanner);
		   	         case 6 -> { 
		   	        	 System.out.println("Exiting...");
		   	             return;
		   	         }
	   	         
	        	 default -> System.out.println("Enter a valid option between 1-6 !!");
	        	    }} catch (InputMismatchException e) {
	        	    System.out.println("Invalid Input !! Enter between (1-6) !");
	        	    scanner.nextLine();
	        	}

	     }
	        
	     
	     System.out.println("Game Over");
	     scanner.close();
}

	 public static void handleMove(Player player, boolean nearEnemy) {
	     if (!nearEnemy) {
	         player.move();
	     } else {
	         System.out.println("Defeat the enemy first!");
	     }
	 }

	 public static void handleAttack(Player player, Enemy[] enemies) {
	     boolean foundEnemy = false;
	     for (Enemy enemy : enemies) {
	         if (Math.abs(enemy.getPosition() - player.getPosition()) <= 1 && enemy.isAlive()) {
	             player.attack(enemy);
	             foundEnemy = true;
	             break;
	         }
	     }
	     if (!foundEnemy) {
	         System.out.println("No enemy nearby to attack!");
	     }
	 }

	 public static void handleInteract(Player player, NPC[] npcs) {
	     boolean foundNPC = false;
	     for (NPC npc : npcs) {
	         if (Math.abs(npc.getPosition() - player.getPosition()) <= 1) {
	             player.interact(npc);
	             foundNPC = true;
	             break;
	         }
	     }
	     if (!foundNPC) {
	         System.out.println("NPC is too far!");
	     }
	 }
	 
	 public static void handleEquipWeapon(Player player, Scanner scanner) {
		    List<Weapon> weapons = player.getInventory().getWeapons();
		    
		    if (weapons.isEmpty()) { 
		        System.out.println("You have no weapons to equip.");
		        return;
		    }

		    System.out.println("Choose a weapon to equip:");
		    for (int i = 0; i < weapons.size(); i++) {
		        Weapon w = weapons.get(i);
		        System.out.println((i + 1) + ". " + w.getName());
		    }
		    try {
		        int choice = scanner.nextInt();
		        if (choice > 0 && choice <= weapons.size()) {
		            Weapon selectedWeapon = weapons.get(choice - 1);
		            player.setWeapon(selectedWeapon);
		            System.out.println("Equipped: " + selectedWeapon.getName());
		        } else {
		            System.out.println("Invalid weapon choice!");
		        }
		    } catch (InputMismatchException e) {
		        System.out.println("Please enter a valid number.");
		        scanner.nextLine();
		    } catch (IndexOutOfBoundsException e) {
		        System.out.println("Weapon choice is out of range.");
		    }

		}
	 
	}