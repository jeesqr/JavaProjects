import java.util.Scanner;
public class main {
    public static void main(String[] args) {
    	Scanner scanner =new Scanner(System.in);
    	char z[][] = new char [3][3];
    	
    	// We show the empty board.
    	System.out.println("Tic Tac Toe!");
    	table(z);
    	
    	// We declare the empty variables for the player 1 and 2.
    	char player1 = ' ';
    	char player2 = ' ';
    	
    	// Assing the the player his symbol.
    	System.out.println("Choose player 'X' or 'O'");
    	player1 = scanner.next().charAt(0);
    	
    	nextMark(z, scanner, player1);
    	
    	if(player1=='O'){
    		player2 = 'X';
    	} else{
    		player2 = 'O';
    	}
    	    	
        
        if(z[1][1]!=player1){
        	z[1][1]=player2;
        	printTable(z);
        	
        	nextMark(z, scanner, player1);
        	
 
        	
        	
        }else if(z[1][1]==player1){
        	z[0][0]=player2;
        	printTable(z);   
        	
        	nextMark(z, scanner, player1);

        	
        	if(z[0][2]==player1){
        		z[2][0]=player2;
        		printTable(z);
        		nextMark(z, scanner, player1);
        			
       			if(z[1][0]!=player1){
       				z[1][0]=player2;
       				printTable(z);
       				System.out.println("Player 2 won!!!");
       				System.out.println("GAME OVER");
        				
       			}else if(z[1][0]==player1){
       				z[1][2]=player2;
       				printTable(z);
        			nextMark(z, scanner, player1);
        				
        			if(z[0][1]==player1){
        				z[2][1]=player2;
        				printTable(z);
       					nextMark(z, scanner, player1);
       					printTable(z);
       					System.out.println("Draw");
       					System.out.println("GAME OVER");
        					
       				}else if(z[2][1]==player1){
       					z[0][1]=player2;
       					printTable(z);
       					nextMark(z, scanner, player1);
       					printTable(z);
       					System.out.println("Draw");
       					System.out.println("GAME OVER");
     			
       				}else{
       					z[0][1]=player2;
       					printTable(z);
       					nextMark(z, scanner, player1);
       					printTable(z);
       					System.out.println("Draw!!!");
       					System.out.println("GAME OVER");
       					}        			       			
       				}		
       			}		
        			
        	else if(z[2][0]==player1){
        		z[0][2]=player2;
        		printTable(z);
       			nextMark(z, scanner, player1);
       			
       			if(z[0][1]!=player1){
       				z[0][1]=player2;
       				printTable(z);
       				System.out.println("Player 2 Wins!!!");
       				System.out.println("GAME OVER");
       				
       			}else if(z[0][1]==player1){
       				z[2][1]=player2;
       				printTable(z);
       				nextMark(z, scanner, player1);
       				
       				if(z[1][0]==player1){
       					z[1][2]=player2;
       					printTable(z);
       					nextMark(z, scanner, player1);
       					System.out.println("Draw!!!");
       					System.out.println("GAME OVER");
       				
       				}else if(z[1][2]==player1){
       					z[1][0]=player2;
       					printTable(z);
       					nextMark(z, scanner, player1);
       					System.out.println("Draw!!!");
       					System.out.println("GAME OVER");
       				
       				}else if(z[2][2]==player1){
       					z[1][2]=player2;
       					printTable(z);
       					nextMark(z, scanner, player1);
       					System.out.println("Draw!!!");
       					System.out.println("GAME OVER");
       				
       				}
       				


       			}
       			
       			
       			
       		 			
  			}
       			
        			
        			
        	}else if (z[0][1]==player1){
          		z[2][1]=player2;
          		printTable(z);
        		nextMark(z, scanner, player1);
          		
          		
          	}else if(z[2][1]==player1){
          		z[0][1]=player2;
          		printTable(z);
        		nextMark(z, scanner, player1);
          		
          		
          	}else if(z[1][0]==player1){
          		z[1][2]=player2;
          		printTable(z);
        		nextMark(z, scanner, player1);
          		
          		
          	}else if (z[1][2]==player1){
          		z[1][0]=player2;
          		printTable(z);
        		nextMark(z, scanner, player1);
          		

        	}else if(z[2][2]==player1){
        		z[0][2]=player2;
        		printTable(z);
        		nextMark(z, scanner, player1);
        		}
  
    }
      
        //if(z[0][0]!=player1 || z[0][2]!=player1 || z[2][0]!=player1 || z[2][2]!=player1){
        	//z[0][0]=player2;
        //} 
        
    
    
    
    public static void nextMark(char[][] z, Scanner scanner, char player) {
    	System.out.println("Where do you place your mark? ['row']['column']");
   	 	System.out.print("row: ");
    	int row = scanner.nextInt();

    	System.out.print("column: ");
    	int column = scanner.nextInt();

    	// Verifica que las coordenadas sean válidas y que la casilla tenga '#'
    	if (row >= 0 && row < 3 && column >= 0 && column < 3 && z[row][column] == '#') {
        	z[row][column] = player;
    	}else {
        	System.out.println("Invalid move or spot already taken!");
        	nextMark(z, scanner, player);
    }
}

    
    
    
    public static void table(char z[][]){
    	for(int col=0; col<3; col++){
        	for(int row=0; row<3; row++){
        		z[col][row] = '#';
        		System.out.print(z[col][row]);
        	}
        	System.out.println();
        }
    }
    
    public static void printTable(char z[][]){
    	for(int col=0; col<3; col++){
        	for(int row=0; row<3; row++){
        		System.out.print(z[col][row]);
        	}
        	System.out.println();
        }
    }
}