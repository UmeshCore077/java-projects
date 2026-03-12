package Practice;

public class Pattern1 {

	public static void main(String[] args) {
		//1121231234
	      for (int i=1;i<=5;i++) {
	    	  for (int j=1;j<i;j++) {
	    		  System.out.print(j);
	    	  }
	    	  System.out.println();
	      }
	      //1111222233334444
	      for(int i=1;i<5;i++) {
	    	  for(int j=0;j<5;j++) {
	    		 System.out.print(i); 
	    	  }
	    	  System.out.println();
	      }
	      for(int i=1;i<5;i++) {
	    	  for(int j=1;j<i;j++) {
	    		  System.out.print("*");
	    		  
	    	  }
	    	  System.out.println();
	    	  
	      }
	      for(int i=1;i<5;i++) {
	    	  for(int j=5;j>i;j--) {
	    		  System.out.print("*");
	    	  }
	    	  System.out.println();
	      }
	      
	      }

	}



