public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int large [] = new int [10];
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        int maxVal = array[0];
			
        if (array[i] > maxVal)  {
			
            maxVal = array[i];
				 
            large[i] = maxVal;
				
        
			}
    
		}
    System.out.println ("Largest 5 is: " + Arrays.toString (Arrays.copyOf (large, 5)));
		

	}


}