import java.util.*;
class TaxCalculator{
	public final static void clearConsole() {
		try {
			final String os = System.getProperty("os.name");
			if (os.contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} 
			else {
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		} 
		catch (final Exception e) {
				//e.printStackTrace();
				System.out.println("Error clearing screen.");
			// Handle any exceptions.
        }
  }
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		boolean Value=true;
	    char Homepage='n';    
		     
		while(Value){
			
			// Clear screen windows.	
			clearConsole();
			System.out.println("                                           __   ______   ________ ________                                              ");
            System.out.println("                                          |  \\ /      \\ |        |        \\                          ");
            System.out.println("                                           \\$$|  $$$$$$\\| $$$$$$$$\\$$$$$$$$                   ");
            System.out.println("                                          |  \\| $$   \\$$| $$__      | $$         ");
            System.out.println("                                          | $$| $$      | $$  \\     | $$            ");
            System.out.println("                                          | $$| $$   __ | $$$$$     | $$                      ");
            System.out.println("                                          | $$| $$__/  \\| $$ ____   | $$                       ");
            System.out.println("                                          | $$ \\$$    $$| $$     \\  | $$         ");
            System.out.println("                                           \\$$  \\$$$$$$  \\$$$$$$$$$  \\$$                 ");
            System.out.println();
            System.out.println();          
            System.out.println(" _______          __   __       _____              _         _____   _    _   _                  _______    ____    _____                ");  
            System.out.println("|__   __|  /\\     \\ \\ / /      / ____|     /\\     | |       / ____| | |  | | | |          /\\    |__   __|  / __ \\  |  __ \\            ");
            System.out.println("   | |    /  \\     \\ v /      | |         /  \\    | |      | |      | |  | | | |         /  \\      | |    | |  | | | |__) |     ");
            System.out.println("   | |   / /\\ \\     > <       | |        / /\\ \\   | |      | |      | |  | | | |        / /\\ \\     | |    | |  | | |  _  /        ");
            System.out.println("   | |  / ____ \\   / ^ \\      | |____   / ____ \\  | |____  | |____  | |__| | | |____   / ____ \\    | |    | |__| | | | \\ \\        ");
            System.out.println("   |_| /_/    \\_\\ /_/ \\_\\      \\_____| /_/    \\_\\ |______|  \\_____|  \\____/  |______| /_/    \\_\\   |_|     \\____/  |_|  \\_\\     ");
            System.out.println();
            System.out.println("=============================================================================================================================");
            System.out.println();
			System.out.println("                                                                                                                                                   ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [01] Withholding Tax                                                                                                                     ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [02] Payable Tax                                                                                                                         ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [03] Income Tax                                                                                                                          ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [04] Social Security Contribution Levy (SSCL) Tax                                                                                        ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [05] Leasing Payment                                                                                                                     ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("          [06] Exit                                                                                                                                ");
			System.out.println("                                                                                                                                                   ");
			System.out.println("                                                                                                                                                   ");



			
			System.out.print("Enter Option -> ");
			int option=input.nextInt();
			
			
			//Clear Screen before Showing result.
            clearConsole();
            
            if(option==1){
				boolean Value1=Value;
				while(Value1){
					
					System.out.println("+----------------------------------------------------------------------+");
					System.out.println("|                          Withholding Tax                             |");
					System.out.println("+----------------------------------------------------------------------+");
					System.out.println("                                                                        ");
					System.out.println("                                                                        ");
					System.out.println("       [1] Rent Tax                                                     ");
					System.out.println("                                                                        ");
					System.out.println("       [2] Bank Interest Tax                                            ");
					System.out.println("                                                                        ");
					System.out.println("       [3] Dividend Tax                                                 ");
					System.out.println("                                                                        ");
					System.out.println("       [4] Exit                                                         ");
					System.out.println("                                                                        ");
					System.out.println("                                                                        ");
					System.out.println("                                                                        ");
					
					System.out.println();
					System.out.print(" Enter an option to continue : -> ");
					int Wd_option =input.nextInt();	
					
					clearConsole();
					
					if(Wd_option==1){
						boolean Value2=Value1;
						while(Value2){
								clearConsole();
						
								System.out.println("+----------------------------------------------------------------------+");
								System.out.println("|                          RENT  TAX                                   |");
								System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
								System.out.println();
								System.out.println();
								
								System.out.print(" Enter youre rent :  ");
								double Amount =input.nextDouble();
								double Final_rent=0;
								if(Amount>0){
									
									System.out.println();// for take space line between  above output and below output
							
									if(Amount>100000){
								
										Final_rent=((Amount-100000)*110/100)-(Amount-100000);
										System.out.println("    You have to pay rent Tax : "+Final_rent);
										
										System.out.println();// for take space line between  above output and below output
									}
									else{
										System.out.println("    You don't have to pay rent Tax.... ");
										
										System.out.println();// for take space line between  above output and below output
									}
							
									System.out.print(" Do you  want to calculate another Rent tax (Y/N) : ");
									char Selection =input.next().charAt(0);	
									if(Selection=='Y' || Selection=='y'){
											Value2=true;	
									}
									else{
										    Value2=false;
										    Value1=false;
										    Homepage='y';
										    
									}
								}else{
									       // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.print(" Do you  want enter the correct value again (y/n) : ");
									char Selection =input.next().charAt(0);
									
									if(Selection=='Y' || Selection=='y'){
											Value2=true;	
									}
									else{
										    Value2=false;
										    Value1=false;
										    Homepage='y';
										    
									}
								}
								clearConsole();
					      }				
				     }
				    else if(Wd_option==2){
						boolean Value2=Value1;
						while(Value2){
								clearConsole();
						
								System.out.println("+----------------------------------------------------------------------+");
								System.out.println("|                         Bank Interest Tax                            |");
								System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
								System.out.println();
								System.out.println();
								
								System.out.print(" Enter youre bank Interest per year :  ");
								double Amount =input.nextDouble();
								double Fb_interest=0;
								if(Amount>0){
									
									    System.out.println();// for take space line between  above output and below output
								
										Fb_interest=Amount*5/100;
										System.out.println("    You have to pay bank Interest Tax per year : "+Fb_interest);
										
										System.out.println();// for take space line between  above output and below output
							
										System.out.print(" Do you  want to calculate another bank Interest tax (Y/N) : ");
										char Selection =input.next().charAt(0);	
										if(Selection=='Y' || Selection=='y'){
												Value2=true;	
										}
										else{
												Value2=false;
												Value1=false;
												Homepage='y';
										    
										}
								}
								else{
									       // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.print(" Do you  want enter the correct value again (y/n) : ");
									char Selection =input.next().charAt(0);
									
									if(Selection=='Y' || Selection=='y'){
											Value2=true;	
									}
									else{
										    Value2=false;
										    Value1=false;
										    Homepage='y';
										    
									}
								}
								clearConsole();
					      }
						
					}
					else if(Wd_option==3){
						boolean Value2=Value1;
						while(Value2){
								clearConsole();
						
								System.out.println("+----------------------------------------------------------------------+");
								System.out.println("|                         Dividend Tax                                 |");
								System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
								System.out.println();
								System.out.println();
								
								System.out.print(" Enter youre total dividend per year :  ");
								double Amount =input.nextDouble();
								double Div_value=0;
								if(Amount>0){
									
									System.out.println();// for take space line between  above output and below output
							
									if(Amount>100000){
								
										Div_value=(Amount-100000)*14/100;
										System.out.println("    You have to pay dividend tax per year : "+Div_value);
										
										System.out.println();// for take space line between  above output and below output
									}
									else{
										System.out.println("    You don't have to pay dividend Tax.... ");
										
										System.out.println();// for take space line between  above output and below output
									}
							
									System.out.print(" Do you  want to calculate another dividend tax (Y/N) : ");
									char Selection =input.next().charAt(0);	
									if(Selection=='Y' || Selection=='y'){
											Value2=true;	
									}
									else{
										    Value2=false;
										    Value1=false;
										    Homepage='y';
										    
									}
								}else{
									       // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
									System.out.println();
									System.out.println();
									
									System.out.print(" Do you  want enter the correct value again (y/n) : ");
									char Selection =input.next().charAt(0);
									
									if(Selection=='Y' || Selection=='y'){
											Value2=true;	
									}
									else{
										    Value2=false;
										    Value1=false;
										    Homepage='y';
										    
									}
								}
								clearConsole();
					      }
						
					}
					else if(Wd_option==4){
						Value1=false;
						Value=true;
						Homepage='y';
					}
		       }
		       clearConsole();
		    }		    		    
					    
			else if(option==2){
				boolean Value1=Value;
				while(Value1){
						clearConsole();
						
						System.out.println("+----------------------------------------------------------------------+");
						System.out.println("|                          Payable Tax                                 |");
						System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
						System.out.println();
						System.out.println();
								
						System.out.print(" Enter youre employee payment monthly :  ");
						double Amount =input.nextDouble();
						final double First_1lax=100000;
						if(Amount>0){
									
							  System.out.println();// for take space line between  above output and below output
							
							  if(Amount<=100000){
								  System.out.println("     You don't have to pay payable Tax.... ");
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(100000<Amount && Amount<=141667){
								  
								  double Final_payabale=(Amount-First_1lax)*6/100;
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale)); //Ex: 2500
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(141667<Amount & Amount<=183333){
								  
								  double Final_payabale=2500+(((Amount-First_1lax)-41667)*12/100); //Ex: 2500+5000=7500
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(183333<Amount & Amount<=225000){
								  
								  double Final_payabale=2500+5000+(((Amount-First_1lax)-(41667*2))*18/100); //Ex: 2500+5000+7500=15000
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(225000<Amount && Amount<=266667){
								  
								  double Final_payabale=2500+5000+7500+(((Amount-First_1lax)-(41667*3))*24/100); //Ex: 2500+5000+7500+10000=25000
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(266667<Amount && Amount<=308333){
								  
								  double Final_payabale=2500+5000+7500+10000+(((Amount-First_1lax)-(41667*4))*30/100); //Ex: 2500+5000+7500+10000+12500=37500
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(308333<Amount){
								  
								  double Final_payabale=2500+5000+7500+10000+12500.99+(((Amount-First_1lax)-(41667*5))*36/100); //Ex: 2500+5000+7500+10000+12500+15000=52500
								  System.out.printf("   You have to pay payable tax : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  
							  
							
							  System.out.print(" Do you  want to calculate another payable tax (Y/N) : ");
							  char Selection =input.next().charAt(0);	
							  if(Selection=='Y' || Selection=='y'){
								  Value1=true;	
							  }
							  else{
									Value1=false;
									Homepage='y';	    
							  }
						}
						else{
									       // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.print(" Do you  want enter the correct value again (y/n) : ");
							  char Selection =input.next().charAt(0);
									
							  if(Selection=='Y' || Selection=='y'){
									 Value1=true;	
							  }
							  else{
								    Value1=false;
								    Homepage='y';			    
							  }
						}
								clearConsole();
			      }	
			}
			else if(option==3){
				boolean Value1=Value;
				while(Value1){
						clearConsole();
						
						System.out.println("+----------------------------------------------------------------------+");
						System.out.println("|                          Income Tax                                  |");
						System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
						System.out.println();
						System.out.println();
								
						System.out.print(" Enter youre total income per year :  ");
						double Amount =input.nextDouble();
						double Final_rent=0;
						final double First_1lax=1200000;
						if(Amount>0){
									
							  System.out.println();// for take space line between  above output and below output
							
							  if(Amount<=1200000){
								  System.out.println("     You don't have to pay income Tax.... ");
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(1200000<Amount && Amount<=1700000){
								  
								  double Final_payabale=(Amount-First_1lax)*6/100;
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale)); //Ex: 30000
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(1700000<Amount & Amount<=2200000){
								  
								  double Final_payabale=30000+(((Amount-First_1lax)-500000)*12/100); //Ex: 30000+60000=7500
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(2200000<Amount & Amount<=2700000){
								  
								  double Final_payabale=30000+60000+(((Amount-First_1lax)-(500000*2))*18/100); //Ex: 2500+5000+7500=15000
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(2700000<Amount && Amount<=3200000){
								  
								  double Final_payabale=30000+60000+90000+(((Amount-First_1lax)-(500000*3))*24/100); //Ex: 2500+5000+7500+10000=25000
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(3200000<Amount && Amount<=3700000){
								  
								  double Final_payabale=30000+60000+90000+120000+(((Amount-First_1lax)-(500000*4))*30/100); //Ex: 2500+5000+7500+10000+12500=37500
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  else if(3700000<Amount){
								  
								  double Final_payabale=30000+60000+90000+120000+150000+(((Amount-First_1lax)-(500000*5))*36/100); //Ex: 2500+5000+7500+10000+12500+15000=52500
								  System.out.printf("   You have to pay income tax per year : %,d%n",Math.round(Final_payabale));
										
								  System.out.println();// for take space line between  above output and below output
							  }
							  
							  
							
							  System.out.print(" Do you  want to calculate another income tax (Y/N) : ");
							  char Selection =input.next().charAt(0);	
							  if(Selection=='Y' || Selection=='y'){
								  Value1=true;	
							  }
							  else{
									Value1=false;
									Homepage='y';	    
							  }
						}
						else{
									       // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.print(" Do you  want enter the correct value again (y/n) : ");
							  char Selection =input.next().charAt(0);
									
							  if(Selection=='Y' || Selection=='y'){
									 Value1=true;	
							  }
							  else{
								    Value1=false;
								    Homepage='y';			    
							  }
						}
								clearConsole();
			      }	
				
			}
			else if(option==4){
				boolean Value1=Value;
				while(Value1){
						clearConsole();
						
						System.out.println("+----------------------------------------------------------------------+");
						System.out.println("|            Social Security Contribution Levy (SSCL) Tax              |");
						System.out.println("+----------------------------------------------------------------------+");
										
										// for take space line between  above output and below output
						System.out.println();
						System.out.println();
								
						System.out.print(" Enter Value Of Good or Service :  ");
						double Amount =input.nextDouble();
						if(Amount>0){
							
							System.out.println();
							System.out.println();
							
							double Sale_tax=Amount*2.5/100;
							double Vog_with_sale=Amount+Sale_tax;
							double Vat=Vog_with_sale*15/100;
							double Total_SSCL_Tax=Sale_tax+Vat;
							System.out.printf("   You have to pay SSCL tax : %,.2f%n",(float)(Math.round(Total_SSCL_Tax)));
							
							System.out.println();
							System.out.println();
							
						    System.out.print(" Do you  want to calculate another SSCL tax (Y/N) : ");
							  char Selection =input.next().charAt(0);	
							  if(Selection=='Y' || Selection=='y'){
								  Value1=true;	
							  }
							  else{
									Value1=false;
									Homepage='y';	    
							  }	
							
						}
						else{
									       // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.println("          Invalid input.....      ");
									        
									        // for take space line between  above output and below output
							  System.out.println();
							  System.out.println();
									
							  System.out.print(" Do you  want enter the correct value again (y/n) : ");
							  char Selection =input.next().charAt(0);
									
							  if(Selection=='Y' || Selection=='y'){
									 Value1=true;	
							  }
							  else{
								    Value1=false;
								    Homepage='y';			    
							  }
						}
								clearConsole();
			              }
                   }
           }
      
     }
}
