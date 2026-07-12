public class GPTCloneBench  {

 public static void main (String h [])  {
	
    Scanner sc = new Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    String binaryStr = "";
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        while (decimal > 0)  {
			
            binaryStr = decimal % 2 + binaryStr;
				
            decimal = decimal / 2;
				
        
			}        
        System.out.println ("binary is:" + binaryStr);
			
    
		}

	}


}