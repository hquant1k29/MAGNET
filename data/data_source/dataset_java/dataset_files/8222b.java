public class GPTCloneBench  {

 public static void main (String h [])  {
	
    Scanner sc = new Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    StringBuilder binaryBuilder = new StringBuilder ();
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        while (decimal > 0)  {
			
            binaryBuilder.append (decimal % 2);
				
            decimal = decimal / 2;
				
        
			}
        String binary = binaryBuilder.reverse().toString();
			
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}