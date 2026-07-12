public class GPTCloneBench  {

public static final void printArray (int [] arr)  {
	
    int i = 0;
		
    System.out.print ("[");
		
    while (i < arr.length)  {
		
        if (i == arr.length - 1) System.out.print (arr [i]);
			
        else System.out.print (arr [i] + ", ");
			
        i++;
			
    
		}
    System.out.println ("]");
		

	}


}