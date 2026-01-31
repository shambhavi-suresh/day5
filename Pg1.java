class Animal{
    void sound(){
        System.out.println("sound");
    }
    }
    class Dog extends Animal{
        void Bark(){
            System.out.println("Barking");
 }
    }
    class Pg1{
     public static void main(String[]args){
        Dog dg=new Dog();
        dg.Bark();
        dg.sound();
     }
    }