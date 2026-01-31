class Animal{
    void action(){
        System.out.println("action performed");
    }
   
    }
    class Mammal extends Animal{
        void sound(){
            System.out.println( "sound ");
        }
    }
    class Dog extends Mammal{
        void Bark(){
            System.out.println("Barking");
 }
    }
    class Pg3{
     public static void main(String[]args){
        Dog dg=new Dog();
       dg.action();
        dg.Bark();
        dg.sound();
      
      

     }
    }
    

