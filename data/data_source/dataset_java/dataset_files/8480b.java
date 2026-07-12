public class GPTCloneBench  {

 public static void main (String h [])  {
	
    Scanner sc = new Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    StringBuffer binaryBuffer = new StringBuffer ();
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        while (decimal > 0)  {
			
            binaryBuffer.insert(0, decimal % 2);
				
            decimal = decimal / 2;
				
        
			}
        String binary = binaryBuffer.toString();
			
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}