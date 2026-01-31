class Animal{
    void sound(){
        System.out.println("sound");
    }
    void run(){
        System.out.println("run");
    }
    }
    class Mammal extends Animal{
        void action(){
            System.out.println( "running");
        }
    }
    class Dog extends Animal{
        void Bark(){
            System.out.println("Barking");
 }
    }
    class Pg2{
     public static void main(String[]args){
        Dog dg=new Dog();
        Mammal mg=new Mammal();
        dg.Bark();
        dg.sound();
        mg.action();
        mg.run();
        

     }
    }
    
