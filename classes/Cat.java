package classes;

import java.lang.*;

public class Cat extends Pet
{
	
    	private String Breed;
	
	
	
	public Cat()
	{	
		super();
	   	System.out.println("Constructor created for Cat");
	}
	
	public Cat(int petID, String color, int age, int weight, double price, int availableQuantity, String Breed)
	
	{
		super(petID,color,age,weight,price,availableQuantity);
	   	System.out.println("\nparameterized-CAT\n");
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
		System.out.println("Cat Color: " + super.getColor());
		System.out.println("Cat Age: " + super.getAge());
		System.out.println("Cat weight: " + super.getWeight());
		System.out.println("Price: " + super.getPrice());
		System.out.println("Available Quantity: " + super.getAvailableQuantity());
		System.out.println("Cat Breed "+ Breed);
                
		
	}
	
 }