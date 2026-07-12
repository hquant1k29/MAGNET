public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    System.out.println ("Main Method Started");
		
    Random rand = new Random();
		
    int max = rand.nextInt(20)+1;
		
    int size = rand.nextInt(max+1);
		
    int [] arr = initializeArr (max, size);
		
    print (arr);
		
    findMinMax (arr);
		
    System.out.println ("Main Method Ended");
		

	}


}