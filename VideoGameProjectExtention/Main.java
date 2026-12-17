package VideoGameProjectExtention;

public class Main {

    public static void main(String[] args) {

        VideoGameCharacter character =
            new VideoGameCharacter("Knight", 100, 1);

        WarriorCharacter warrior =
            new WarriorCharacter("Warrior", 120, 2, 50, 30);

        MageCharacter mage =
            new MageCharacter("Wizard", 80, 3, 100);

        System.out.println("===== ORIGINAL CHARACTERS =====");

        character.displayCharacter();

        warrior.displayWarrior();

        mage.displayMage();


        character.updateCharacter("Knight", 20, 1);

        warrior.updateCharacter("Warrior", 15, 1);
        warrior.trainWarrior(10, 5);

        mage.updateCharacter("Wizard", 10, 1);
        mage.castSpell();
        mage.castSpell();
        mage.restoreMana(20);


        System.out.println("\n===== UPDATED CHARACTERS =====");

        character.displayCharacter();

        warrior.displayWarrior();

        mage.displayMage();
    }
}