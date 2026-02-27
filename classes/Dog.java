package classes;

import java.lang.*;

public class Dog extends Pet
{
	
    	private String Breed;
	
	
	
	public Dog()
	{	
		super();
	   	System.out.println("Constructor created for Dog");
	}
	
	public Dog(int petID, String color, int age, int weight, double price, int availableQuantity, String Breed)
	
	{
		super(petID,color,age,weight,price,availableQuantity);
	   	System.out.println("\nparameterized-DOG\n");
		this.Breed= Breed;
		
		
	}
		
	public void setBreed(String Breed)
	{
	    this.Breed= Breed;	
	}
	public String getBreed( ) {return Breed;}
   
 	public void showDetails( )
	{
                
		System.out.println("Pet ID: " + super.getPetID());
		System.out.println("Dog Color: " + super.getColor());
		System.out.println("Dog Age: " + super.getAge());
		System.out.println("Dog weight: " + super.getWeight());
		System.out.println("Price: " + super.getPrice());
		System.out.println("Available Quantity: " + super.getAvailableQuantity());
		System.out.println("Dog Breed "+ Breed);
                
		
	}
	
 }