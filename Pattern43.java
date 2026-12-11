package com.practice.patternprogram;

//A B C D E 
//E F G H I 
//I J K L M 
//M N O P Q 
//Q R S T U 


public class Pattern43 {
	
	public static void main(String[] args) {
		
		char ch = 'A';
		
		for(int i = 1; i <= 5; i++)
		{
			
			for(int j = 1; j <= 5; j++)
			{
				
		       System.out.print(ch+" ");
		       ch++;
				
			}
			
	        ch = (char) (ch - 1);
			System.out.println();
			
		}
		
	}

}
