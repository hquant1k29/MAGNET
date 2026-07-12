public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] arr = new int [10];
		
    arr[0] = 2;
		
    System.out.print (arr[0]);
		
    int i = 1;
		
    do  {
		
        arr[i] = arr[i-1] + 2;
			
        System.out.print (" " + arr[i]);
			
        i++;
			
    
		} while (i < arr.length);
		

	}


}