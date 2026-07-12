public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int len = args.length;
		
    if (len <= 0)  {
		
        System.out.println (" ERROR: Please input a value of 1-5");
			
        System.exit (0);
			
    
		}
    int j = 0;
		
    for (int i = 0;
		
    i <= len;
		 i ++)  {
		
        while (j <= i)  {
			
            System.out.print ("*");
				
            j++;
				
        
			}
        System.out.println ("");
			
    
		}

	}


}