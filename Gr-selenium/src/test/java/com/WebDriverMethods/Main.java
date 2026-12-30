package com.WebDriverMethods;

public class Main {

	public static void main(String[] args) {
		Animal a=new Dog();
		
		a.eat();
		
		Dog d=(Dog)a;
		d.bark();
	}

}
