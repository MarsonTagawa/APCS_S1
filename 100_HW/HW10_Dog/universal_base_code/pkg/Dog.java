package pkg;
import java.util.Scanner;
import java.util.Random;


public class Dog {
	String name;
	int age;
	String breed;
	public Dog() {
		name="Clifford";
		age=1;
		breed="dog dog";
	}
	public Dog(String name) {
		this.name=name;
		this.age=3;
		this.breed="big red dog";
	}
	public Dog(String name,String breed) {
		this.name=name;
		this.age=3;
		this.breed=breed;
	}
	public Dog(String name,int age) {
		this.name=name;
		this.age=age;
		this.breed="dog dog";
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	
	public void setBreed(String breed) {
		this.breed=breed;
	}
	public String getBreed() {
		return breed;
	}
	
	
	public boolean isSleeping(){
		return (0.5>Math.random());
	}
	
	public void bark(){
		System.out.println(this.name + ": bark!");
	}
}
