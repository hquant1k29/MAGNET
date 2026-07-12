public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int minLim = 700, maxLim = 7000, counter = 70000, min = maxLim, max = minLim, randomInteger;
		
    for(int index = 0;
		 index < counter;
		 index++) {
		
        randomInteger = (int)(Math.random() * (maxLim - minLim)) + minLim;
			
        if (randomInteger < minLim || randomInteger > maxLim) System.err.println("Number Out of Limit : " + randomInteger);
			
        else System.out.println(randomInteger);
			
        min = Math.min(min,randomInteger);
			 max = Math.max(max,randomInteger);
			
    
		}
    System.out.printf("Produced %d numbers from %d to %d%n", counter, min, max);
		

	}


}