public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int lowerLimit = 500, upperLimit = 5000, totalNumbers = 50000, smallest = upperLimit, largest = lowerLimit, num;
		
    Random util = new Random();
		
    for (int k = 0;
		 k < totalNumbers;
		 k++) {
		
        num = lowerLimit + (int)(Math.random() * ((upperLimit - lowerLimit) + 1));
			
        if (num < lowerLimit || num > upperLimit) System.err.println("Number Out Of Bounds : " + num);
			
        else System.out.println(num);
			
        smallest = Math.min(smallest, num);
			 largest = Math.max(largest, num);
			
    
		}
    System.out.println("Generated "+totalNumbers+" numbers from "+smallest+" to "+largest);
		

	}


}