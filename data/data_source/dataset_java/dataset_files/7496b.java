public class GPTCloneBench  {

 public static void main (String h [])  {
	
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        String binary = "";
			
        for (;
			decimal > 0;
			decimal /= 2)  {
			
            binary = (decimal % 2) + binary;
				
        
			}
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}