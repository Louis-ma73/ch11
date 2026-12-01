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
       public int getHappiness() { return h
