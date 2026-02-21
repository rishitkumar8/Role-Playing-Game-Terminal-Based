package items;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Weapon> weapons = new ArrayList<>();

    public void addWeapon(Weapon weapon) {
        weapons.add(weapon);
        System.out.println(weapon.getName() + " added to inventory!");
    }

    public void showInventory() {
        if (weapons.isEmpty()) {
            System.out.println("Inventory: Empty");
        } else {
            System.out.println("Inventory:");
            for (Weapon w : weapons) {
                System.out.println("- " + w.getName() + " (Damage: " + w.getDamage() + ")");
            }
        }
    }

    public List<Weapon> getWeapons() {
        return weapons;
    }
}
