package com.nit.abstraction;

import com.nit.abstraction.Cat.AnimalCheckup;

abstract class Animal {

	 abstract void checkup();

}

class Lion extends Animal {

	@Override
	 void checkup() {
		System.out.println("Lion checkup");
	}

}

class Dog extends Animal {

	@Override
	public void checkup() {
		System.out.println("Dog checkup");

	}

}

class Cat extends Animal {

	@Override
	public void checkup() {
		System.out.println("Cat checkup");

	}

	class AnimalCheckup {

		public static void animalChekup(Animal animal[]) {

			for (Animal a : animal) {
				a.checkup();
			}
		}

	}

}

public class AbstractWithArray {

	public static void main(String[] args) {

		Lion lion[] = { new Lion(), new Lion(), new Lion() };

		Dog dog[] = { new Dog(), new Dog(), new Dog(), new Dog() };

		Cat cat[] = { new Cat(), new Cat() };
		AnimalCheckup.animalChekup(lion);
		AnimalCheckup.animalChekup(dog);
		AnimalCheckup.animalChekup(cat);

	}

}
