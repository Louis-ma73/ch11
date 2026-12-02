public class VirtualPet {
       private String name;
       private int hunger;
       private int happiness;
       
       public VirtualPet(String name) {
          this (name, 5, 5);
       }
       
       public VirtualPet(String name, int hungert, int happiness) {
           this.name = name;
           this.henger = clamp(hunger);
           this.happiness = clamp(happiness);
       }
       
       private static int clamp(int value) {
           if (value < 0) return 0;
           if (value > 10) return 10;
           return value;
       }
       
       public String getName() { return name; }
       public int getHunger() { return hunger; }
       public int getHappiness() { return happiness);
       }

        private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 10) return 10;
        return value;
    }

    public String getName() { return name; }
    public int getHunger() { return hunger; }
    public int getHappiness() { return happiness; }

    public void feed() {
        hunger = clamp(hunger - 3);
    }

    public void play() {
        happiness = clamp(happiness + 2);
        hunger = clamp(hunger + 1);
    }

    public boolean isHappy() {
        return happiness >= 7 && hunger <= 4;
    }

    public String toString() {
        return name + " (hunger " + hunger + ", happiness " + happiness + ")";
    }
}

