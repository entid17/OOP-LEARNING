/* public class Animal2 {
    public void makeSound() {System.out.println("Animal sound"); }
}

class Dog2 extends Animal2 {
    public void makeSound() {System.out.println("Woof woof"); }
}

class Cat2 extends Animal2 {
    public void makeSound() {System.out.println("Meow meow"); }
}

class Duck2 extends Animal2 {}

class Zoo2 {
    public static void main(String args[]) {
        Animal2 a = new Dog2();
        Cat2 c = (Cat2) a;
        c.makeSound();
    }
} */

// Trình biên dịch thành công vì cả Dog2 và Cat2 đều kế thừa thành công Animal2
// Chạy chương trình sinh ra lỗi java.lang.ClassCastException


//                                                  SỬA LẠI LỖI

public class Animal2 {
    public void makeSound() {System.out.println("Animal sound"); }
}

class Dog2 extends Animal2 {
    public void makeSound() {System.out.println("Woof woof"); }
}

class Cat2 extends Animal2 {
    public void makeSound() {System.out.println("Meow meow"); }
}

class Duck2 extends Animal2 {}

class Zoo2 {
    public static void main(String args[]) {
        Animal2 a = new Dog2();
        if (a instanceof Cat2) {
        Cat2 c = (Cat2) a;
        c.makeSound();}

        else System.out.println("Đây không phải là mèo!");
    }
}