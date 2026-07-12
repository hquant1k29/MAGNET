public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    int [] values = new int [10];
		
    System.out.print (values [0]);
		
    for (int i = 1;
		
    i < values.length;
		 i ++)  {
		
        if (i == 1)  {
			
            values [i] = 2;
				
        
			} else  {
			
            values [i] = values [i - 1] + 2;
				
        
			}
        System.out.print (" " + values [i]);
			
    
		}

	}


}