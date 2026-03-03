package Day4;

import java.util.Scanner;

public class While_Test {


	    public static void main(String[] args) {
//	        while(){ without condition it is syntaax error
//	            System.out.println("H");
//	        }
//	        while(false){//it gives error
//	            System.out.println("HI");
//	        }
//	        do{
//	            System.out.println("Ho");
//	        }
//	        while ();//Compile time error
//	        int i=1;
//	        for(System.out.println("hi");i<10;i++){
//	            System.out.println("ho");
//	        }//1 hi infinite ho
//	        int i=1;
//	        for(System.out.println("hi");i<5; System.out.println("incre")){
//	            System.out.println("Hiiiiii");
//	        }//error
	        Scanner sc=new Scanner(System.in);
	        boolean b=true;

	        while(b) {
	        	System.out.println("Enter Any Number to check");
	            int fact = sc.nextInt();
	            int ans = 1;
	            for (int i = 1; i <= fact; i++) {
	                ans *= i;
	            }
	            System.out.println(ans);
	            
	            System.out.println("Wish to continue(Y/y) or exit(N/n)");
	            char c = sc.next().charAt(0);
	          
	                
	                if (c != 'Y' && c != 'y') {
	                    b = false;
	                    System.out.println("Exiting...");
	                
	            }

	        }


	    }
	}
	
	

