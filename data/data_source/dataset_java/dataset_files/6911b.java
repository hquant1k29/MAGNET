public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    System.out.println ("Main Method Started");
		
    int size = 10;
		
    int max = 25;
		
    int [] arr = initializeArr (max, size);
		
    print (arr);
		
    findMinMax (arr);
		
    System.out.println ("Main Method Ended");
		

	}


}