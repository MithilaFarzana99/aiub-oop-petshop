package interfaces;


import java.lang.*;

import classes.Pet;

import classes.PetShop;


public interface PetShopOperations
{
	boolean insertPet(Pet a);
	boolean removePet(Pet a);
	void showAllPet();
	Pet searchPet(int petID);
	
}