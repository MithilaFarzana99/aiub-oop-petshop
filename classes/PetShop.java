package classes;


import java.lang.*;
import interfaces.PetShopOperations;

public class PetShop implements PetShopOperations
{
	private String name;
	private Pet Pets[] =new Pet [100];	
	
	public PetShop()
	{
		System.out.println("Empty PetShop");
	}
	public PetShop(String name)
	{
		System.out.println("Parameterized PetShop");
		this.name = name;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName(){return name;}
	
	
	public boolean insertPet(Pet a)
	{
		boolean flag = false;
		
		for(int i=0; i<Pets.length; i++)
		{
			if(Pets[i] == null)
			{
				Pets[i] = a;
				flag = true;
				break;
			}
		}
		return flag;
	}

	public boolean removePet(Pet a)
	{
		boolean flag = false;
		
		for(int i=0; i<Pets.length; i++)
		{
			if(Pets[i] == a)
			{
				Pets[i] = a;
				flag = true;
				break;
			}
		}
		return flag;
	}

	public void showAllPet()
	{
		for(int i=0; i<Pets.length; i++)
		{
			if(Pets[i] != null)
			{
				System.out.println("+++");
				Pets[i].showDetails();
				System.out.println();
			}
		}
	}
	
	public Pet searchPet(int petID)
	{
		Pet a = null;
		
		for(int i=0; i<Pets.length; i++)
		{
			if(Pets[i] != null)
			{
				if(Pets[i].getPetID() == petID)
				{
					a = Pets[i];
					break;
				}
			}
		}
		return a;
	}
	
	
	
	public void showDetails()
	{
		System.out.println("-----");
		System.out.println("PetShop: " + name);
		this.showAllPet();
		
	}
}