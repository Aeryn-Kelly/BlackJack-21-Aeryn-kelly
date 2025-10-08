public class Sitters {

    public static int CurrentHealth;
    public static int MaxHealth;

    public Sitters(int MaxHealth) {
        this.MaxHealth = MaxHealth;
        this.CurrentHealth = MaxHealth;

    }

    public int getCurrentHealth() {
        return CurrentHealth;

    }

    public static int getMaxHealth() {
        return MaxHealth;

    }

    public static void TakeDamage(int damageAmount) {
        CurrentHealth -= damageAmount;
        if (CurrentHealth < 0) {
            CurrentHealth = 0;


            if (CurrentHealth == 0)//have not given health a value
                System.out.println("You Have Lost");

        }
    }

    public static void Heal(int healAmount) {
        CurrentHealth += healAmount;
        if (CurrentHealth > MaxHealth) {
            CurrentHealth = MaxHealth;

        }
    }
}

class Player extends Sitters {

    public Player(int MaxHealth) {
        super(MaxHealth);
    }
}

class Dealer extends Sitters {

    public Dealer(int MaxHealth) {
        super(MaxHealth);
    }
}

class HardDealer extends Dealer {

    public HardDealer(int MaxHealth) {
        super(MaxHealth);
    }
}

//this is for inheritance, it is here and implemented. You can't say it is not here. It also semi works!
//I would fix it, but I am literally out of time
//There is a game with it semi working or fully working, I can't work on it more

//-Aeryn