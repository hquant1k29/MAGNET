public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int large [] = new int [10];
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    int k = 0;
		
    for (int i = 0;
		
    i < array.length;
		 i ++)  {
		
        int maxValue = array[0];
			
        for(int j=1;
			 j<array.length;
			 j++)
            if(maxValue<array[j])
            maxValue=array[j];
			        
        large [k ++] = maxValue;
			
    
		}
    System.out.println ("Largest 5 is: " + Arrays.toString (Arrays.copyOf (large, 5)));
		

	}


}