package classes;

import java.lang.*;
import interfaces.PetOperations;

public abstract class Pet implements PetOperations
{
	private int petID;
	private String color;
	private int age;
	private int weight;
	private double price;
	private int availableQuantity;

	public Pet( )  
	{
	    System.out.println("Empty");
	}
	public Pet(int petID, String color, int age, int weight, double price, int availableQuantity)  
	{
	System.out.println("\n **** \n");
        System.out.println("parameterized");
		this.petID= petID;
		this.color=color;
		this.age=age;
		this.weight=weight;
		this.price= price;
		this.availableQuantity= availableQuantity;
	}
      
	public void setPetID(int petID)
	{
		this.petID= petID;
	}
	public void setColor(String color)
	{
		this.color= color;
	}
	public void setAge(int Age)
	{
		this.age= age;
	}
	public void setWeight(int weight)
	{
		this.weight= weight;
	}
	public void setPrice(double price)
	{
		this.price= price;
	}
	public void setAvailableQuantity(int availableQuantity)
	{
		this.availableQuantity= availableQuantity;
	}
	
	
	public int getPetID()
	{
		return petID;
	}
	public String getColor()
	{
		return color;
	}
	public int getAge()
	{
		return age;
	}
	public int getWeight()
	{
		return weight;
	}
	public double getPrice()
	{
		return price;
	}
	public int getAvailableQuantity()
	{
		return availableQuantity;
	}
	
	
	public abstract void showDetails();
	
	

	public boolean buypet(int amount)
	{
	   boolean flag = false;
	   if (amount>0)
	   {
	         availableQuantity += amount;
		     flag=true;
	   }
	  
		return flag;
	}
	public boolean sellpet(int amount)
	{ 
	  boolean flag = false;
	  if(amount>0 && amount<=availableQuantity)
	    {
		   availableQuantity -= amount;
		   flag= true;
		}
	  
		return flag;
	}
	

	
 }