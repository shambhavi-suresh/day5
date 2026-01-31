class Animal{
    void run(){
        System.out.println("hello");
    }
    }
    class Dog extends Animal{
        Dog(){
        super.run();
        }
    
        void sound(){
            System.out.println("hi");
 }
    }
    class Pg6{
     public static void main(String[]args){
        Dog dg=new Dog();
     
        dg.sound();
     }
    }