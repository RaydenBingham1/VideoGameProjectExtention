package VideoGameProjectExtention;
public class MageCharacter extends VideoGameCharacter {

    private int mana;
    private int spellsCast;

    public MageCharacter(String name, int health, int level, int mana) {

        super(name, health, level);

        this.mana = mana;
        this.spellsCast = 0;
    }

    public void castSpell() {

        if (mana >= 10) {
            mana -= 10;
            spellsCast++;

            System.out.println(getName() + " cast a spell!");
        } else {
            System.out.println("Not enough mana!");
        }
    }

    public void restoreMana(int amount) {
        mana += amount;
    }

    public void displayMage() {
        displayCharacter();

        System.out.println("Mana: " + mana);
        System.out.println("Spells Cast: " + spellsCast);
        System.out.println("--------------------");
    }
}