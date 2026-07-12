public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int lowerLim = 400, upperLim = 4000, totalNum = 40000, minimum = upperLim, maximum = lowerLim, randomNum;
		
    Random randObj = new Random();
		
    for(int counter = 0;
		 counter < totalNum;
		 counter++) {
		
        randomNum = (int)(Math.random() * upperLim) + lowerLim;
			
        if (randomNum<lowerLim || randomNum>upperLim) System.err.println("Output Value Not in Desired Range :" + randomNum);
			
        else System.out.println(randomNum);
			
        minimum=Math.min(minimum,randomNum);
			 maximum=Math.max(maximum,randomNum);
			
    
		}
    System.out.println("Generated "+ totalNum + " numbers from " + minimum + " to " + maximum);
		

	}


}