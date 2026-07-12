public class GPTCloneBench  {

public static void main (String h [])  {
	
    int decimal = Integer.parseInt(h[0]);
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        String binary = "";
			
        while (decimal > 0)  {
			
            binary = (decimal % 2) + binary;
				
            decimal = decimal / 2;
				
        
			}
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}