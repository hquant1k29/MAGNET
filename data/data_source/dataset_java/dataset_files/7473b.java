public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    System.out.println ("Main Method Started");
		
    int size = 6;
		
    int max = 10;
		
    int [] arr = initializeArr (max, size);
		
    print (arr);
		
    findMinMax (arr);
		
    System.out.println ("Main Method Ended");
		

	}


}