public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] number = new int[N];
		
    for (int iterator = 0;
		 iterator < number.length;
		 iterator++)
        number[iterator] = iterator;
		
    Random randGenerator = new Random();
		
    int randIdx, randVal;
		
    for (int iterator = 0;
		 iterator < number.length;
		 iterator++)  {
		
        randIdx = randGenerator.nextInt(number.length);
			
        randVal = number[randIdx];
			
        number[randIdx] = number[iterator];
			
        number[iterator] = randVal;
			
    
		}

	}


}