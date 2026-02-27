import java.lang.*;
import java.util.Scanner;
import fileio.*;
import classes.*;

public class Start
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		PetShop p = new PetShop();
		p.setName(" Levi Pet Store");
		FileReadWriteDemo frwd = new FileReadWriteDemo();
		
		System.out.println(" ^-^ ");
		System.out.println("WelCome to" +p.getName());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
		
		boolean repeat = true;
		
		while(repeat)
		{
			
			System.out.println("What do you want to do?");
			System.out.println("\t1. Pet Management");
			System.out.println("\t2. PetShop Management");
			System.out.println("\t3. EXIT");
			
			
			System.out.println();
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			
			
			switch(choice)
			{
				case 1:
					
					System.out.println("─_─");
					System.out.println("PET MANAGEMENT");
					System.out.println("_________________");
					
					System.out.println();
					System.out.println("Choose:");
					System.out.println("\t1. Insert New Pet");
					System.out.println("\t2. Remove Existing Pet");
					System.out.println("\t3. Search Pet");
					System.out.println("\t4. Show All Pet");
					System.out.println("\t5. Go Back");
					System.out.println();
					
					System.out.print("You chose: ");
					int pp1 = sc.nextInt();
					
					switch(pp1)
					{
						case 1:
							System.out.println("!!!!!");
							System.out.println("Now, Insert New Pet");
							System.out.println("______________________");
							
								
							System.out.println();
							System.out.println("Which type of pet?");
							System.out.println("\t1. Dog");
							System.out.println("\t2. Cat");
							System.out.println("\t3. Go Back");
								
							System.out.println("Choose one: ");
							int cc = sc.nextInt();
								
								
							if(cc == 1)
								
								{	System.out.println("^___^");
										System.out.println("We have a new DOG");
										System.out.println("____________________");
										System.out.println();	
										
										System.out.print("Enter Pet ID: ");
										int petID1 = sc.nextInt();
										System.out.print("Enter Pet Color: ");
										String color1 = sc.next();
										System.out.print("Enter Pet Age: ");
										int age1 = sc.nextInt();
										System.out.print("Enter Pet Weight: ");
										int weight1 = sc.nextInt();
										System.out.print("Enter Pet Price: ");
										int price1 = sc.nextInt();
										System.out.print("Enter Dog breed:");
										String breed1= sc.next();
										System.out.print("Enter Dog quantity:");
										int q1= sc.nextInt();
									
										Dog c= new Dog(petID1,color1,age1,weight1,price1,q1,breed1);
										
									if(p.insertPet(c))
									{
										System.out.println("Pet " + c.getPetID() + " has been inserted  " );
									}
									else
									{
										System.out.println("Pet " + c.getPetID() + " can NOT be inserted  " );
									}
									
										
								}
							else if(cc == 2)
								{		System.out.println("^___^");
										System.out.println("We have a new CAT");
										System.out.println("____________________");
										System.out.println();
										
										System.out.print("Enter Pet ID: ");
										int petID1 = sc.nextInt();
										System.out.print("Enter Pet Color: ");
										String color1 = sc.next();
										System.out.print("Enter Pet Age: ");
										int age1 = sc.nextInt();
										System.out.print("Enter Pet Weight: ");
										int weight1 = sc.nextInt();
										System.out.print("Enter Pet Price: ");
										int price1 = sc.nextInt();
										System.out.print("Enter Cat breed:");
										String breed1= sc.next();
										System.out.print("Enter Cat quantity:");
										int q1= sc.nextInt();
									
										Cat d= new Cat(petID1,color1,age1,weight1,price1,q1,breed1);
										if(p.insertPet(d))
											{
												System.out.println("Pet " + d.getPetID() + " has been inserted" );
											}
										else
											{
												System.out.println("Pet " + d.getPetID() + " can NOT be inserted" );
											}
									
										
																
								}
							else if(cc == 3)
								{
									System.out.println("__________");
									System.out.println("Going Back :)");
									System.out.println(":) :) :) :)");
								}
									
							else
							{
								System.out.println(" Invalid!!!!! No new PET for you :( :( :( ");
							}
							System.out.println();
							break;
							
						
							
						case 2:
						
							System.out.println("!!!!!!");
							System.out.println("You have chose to Remove a Pet");
							System.out.println("__________________________________________");
							System.out.print("Enter Pet ID to remove: ");
							int petID2 = sc.nextInt();
							
							Pet p2 = p.searchPet(petID2);
							
							if(p2 != null)
							{
								System.out.println("***Pet Found to remove***");
								if(p.removePet(p2))
								{
									System.out.println("Pet " + p2.getPetID() + " has been Removed");
								}
							}
							else
							{
								System.out.println("***Pet NOT Found and Can NOT be Removed***");
							}
							System.out.println();
							break;
							
						case 3:
						
							System.out.println("!!!!!!!");
							System.out.println("Search Pet");
							System.out.println("_____________");
							System.out.println();
							
							System.out.print("Enter Pet ID for searching: ");
							int petID3 = sc.nextInt();
							
							Pet p3 = p.searchPet(petID3);
							
							if(p3 != null)
							{
								System.out.println("+++ PET FOUND +++");
								p3.showDetails();
							}
							else
							{
								System.out.println(":( No Pet Found :(");
							}
							System.out.println();
							break;
							
							
						case 4:
						
							System.out.println("!!!!!!!!");
							System.out.println("See All Pet");
							System.out.println("_________________");
							System.out.println();
							
							p.showAllPet();
							
							break;
							
							
						case 5:
						
							System.out.println("!!!!!!!!!");
							System.out.println("You have chose to Go Back");
							System.out.println("Going Back. Bye!!");
							System.out.println();
							break;
							
						default: 
						
							System.out.println("###");
							System.out.println("Invalid");
							System.out.println("______oopsie______");
							System.out.println();
							
							
							
							break;
					}
					System.out.println();
					break;	
				case 2:
					
					System.out.println("*WELCOME TO LEVI PETSHOP*");
					System.out.println("Opening PetShop Management");
					System.out.println("_____________________________");
					
					System.out.println();
					System.out.println("You have the following options:");
					System.out.println("\t1. Buy pet");
					System.out.println("\t2. Sell pet");
					System.out.println("\t3. Show All Tradings");
					System.out.println("\t4. Go Back");
					System.out.println();
					
					System.out.print("You chose: ");
					int qq = sc.nextInt();
					
					switch(qq)
					{
						case 1:
							System.out.println("^^^^^^^^^^^^^^^^^^^^^");
							System.out.println("You can BUY PET now");
							System.out.println("_______________________");
							System.out.println();
							
							System.out.print("Enter Pet Price: ");
							int price1  = sc.nextInt();
							
							if (price1<60000)
										{
											System.out.println("!!!!!");
											System.out.println("Now, Insert New Pet");
											System.out.println("______________________");
											
												
											System.out.println();
											System.out.println("Which type of pet?");
											System.out.println("\t1. Dog");
											System.out.println("\t2. Cat");
											
												
											System.out.println("Choose one: ");
											int cc = sc.nextInt();
												
												
											if(cc == 1)
												
											{	System.out.println("^___^");
													System.out.println("We have a new DOG");
													System.out.println("____________________");
													System.out.println();	
													
													System.out.print("Enter Pet ID: ");
													int petID1 = sc.nextInt();
													System.out.print("Enter Pet Color: ");
													String color1 = sc.next();
													System.out.print("Enter Pet Age: ");
													int age1 = sc.nextInt();
													System.out.print("Enter Pet Weight: ");
													int weight1 = sc.nextInt();
													System.out.print("Enter Dog breed:");
													String breed1= sc.next();
													System.out.print("Enter Dog quantity:");
													int q1= sc.nextInt();
												
													Dog c= new Dog(petID1,color1,age1,weight1,price1,q1,breed1);
													Pet p1 = p.searchPet(petID1);
														
													if(p1.buypet(q1))
													{
														System.out.println(" You have successfully bought a Pet");
														frwd.writeInFile("Pet " + c.getPetID() + " has been bought ");
													}
													else
													{
														System.out.println("!! Invalid !! " );
													}
													
													
											}
											else 
											{		System.out.println("^___^");
													System.out.println("We have a new CAT");
													System.out.println("____________________");
													System.out.println();
													
													System.out.print("Enter Pet ID: ");
													int petID1 = sc.nextInt();
													System.out.print("Enter Pet Color: ");
													String color1 = sc.next();
													System.out.print("Enter Pet Age: ");
													int age1 = sc.nextInt();
													System.out.print("Enter Pet Weight: ");
													int weight1 = sc.nextInt();
													System.out.print("Enter Cat breed:");
													String breed1= sc.next();
													System.out.print("Enter Cat quantity:");
													int q1= sc.nextInt();
												
													Cat d= new Cat(petID1,color1,age1,weight1,price1,q1,breed1);
													Pet p2= p.searchPet(petID1);
													if(p2.buypet(q1))
														{	
															System.out.println(" You have successfully bought a Pet");
															frwd.writeInFile("Pet " + d.getPetID() + " has been bought ");
														}
													else
														{
															System.out.println("!! Invalid !! " );
														}
												
													
											 }
										}
							else 
							{
								System.out.println("!!!!Will not buy!!!!");
							}
										
							
							
										
							
							System.out.println();
							break;
							
						case 2:
						
							System.out.println("^^^^^^^^^^^^^^^^^^^^^");
							System.out.println("You can now SELL PET");
							System.out.println("________________________");
							System.out.println();
							
							System.out.print("Enter Pet ID: ");
							int petID2 = sc.nextInt();
							
							Pet p2 = p.searchPet(petID2);
							
							if(p2 != null)
							{
								System.out.println("#Valid Pet#");
								
								System.out.println();
									
								System.out.println("Quantity: " + p2.getAvailableQuantity());
									
								System.out.print("how many do you want to sell? : ");
										int l = sc.nextInt();
									
										if(p2.sellpet(l))
										{
											System.out.println(" You have successfully sold a Pet");
											frwd.writeInFile("Pet"+ p2.getPetID() + "is sold");
										}
										
										else
										{
										System.out.println("!!! Invalid !!!");
										}
							}			
							else
							{
								System.out.println("!!! Invalid Pet !!!");
							}
								
							
							System.out.println();
							break;
						case 3:
						
							System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
							System.out.println("You have chose to See All Tradings");
							System.out.println();
							
							frwd.readFromFile();
							
							break;
		
						case 4:
						
							System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^");
							System.out.println("You have chose to Go Back");
							System.out.println("BYEBYE");
							System.out.println();
							break;
							
						default: 
						
							System.out.println("X X X");
							System.out.println("Invalid Option");
							System.out.println();
							break;
					
					
				
					}
					
					break;
					
				case 3:
						
					System.out.println("^-^");
					System.out.println("You have chose to Exit");
					System.out.println("-___BYE___-");
					
					repeat = false;
					break;
					
				default:
	
					System.out.println();
					System.out.println("!!!!!Invalid Choice!!!!!");
					System.out.println("****************************");
					
					break;
			}		
		}			
	}
}			