package VideoGameProjectExtention;
public class WarriorCharacter extends VideoGameCharacter {

    private int strength;
    private int armor;

    // Constructor
    public WarriorCharacter(String name, int health, int level,
                            int strength, int armor) {

        super(name, health, level);

        this.strength = strength;
        this.armor = armor;
    }

    // Method to improve the warrior
    public void trainWarrior(int strengthIncrease, int armorIncrease) {
        strength += strengthIncrease;
        armor += armorIncrease;
    }

    // Display warrior information
    public void displayWarrior() {
        displayCharacter();

        System.out.println("Strength: " + strength);
        System.out.println("Armor: " + armor);
        System.out.println("--------------------");
    }
}