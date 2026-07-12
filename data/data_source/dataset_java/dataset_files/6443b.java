public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    System.out.println ("Main Method Started");
		
    double max = Math.random() * 10;
		 
    int size = (int)(Math.random() * max);
		
    int [] arr = initializeArr (max, size);
		
    print (arr);
		
    findMinMax (arr);
		
    System.out.println ("Main Method Ended");
		

	}


}