public class GPTCloneBench  {

public static void main (String h [])  {
	
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    if (decimal <= 0)  {
		 System.out.println ("Please Enter more than 0");
			 
		} 
    else  {
		
        StringBuilder binary = new StringBuilder();
			
        while (decimal > 0)  {
			
            binary.insert(0, decimal % 2);
				
            decimal /= 2;
				
        
			}
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}