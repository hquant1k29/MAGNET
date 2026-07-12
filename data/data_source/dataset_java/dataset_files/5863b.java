public class GPTCloneBench  {

public void primeFactor ()  {
	
    input = sc.nextInt ();
		
    for (num = 1;
		 num <= input;
		 num ++)  {
		
        if (isPrime (num))  {
			
            if (divide (num))  {
				
                System.out.print (num + " ");
					
            
				}
        
			}
    
		}

	}


}