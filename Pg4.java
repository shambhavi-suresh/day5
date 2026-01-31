class Animal{
    void sound(){
        System.out.println("sound");
    }
    }
    class Dog extends Animal{
        @Override
        void sound(){
            System.out.println("Barking");
 }
    }
    class Pg4{
     public static void main(String[]args){
        Dog dg=new Dog();
     
        dg.sound();
     }
    }