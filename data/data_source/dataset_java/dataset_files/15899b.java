public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] numsArr = new int[N];
		
    for (int a = 0;
		 a < numsArr.length;
		 a++) 
        numsArr[a] = a;
		
    Random randomGen = new Random();
		
    for (int a = 0;
		 a < numsArr.length;
		 a++)  {
		
        int randomIndex = randomGen.nextInt(numsArr.length);
			
        int temp = numsArr[randomIndex];
			
        numsArr[randomIndex] = numsArr[a];
			
        numsArr[a] = temp;
			
    
		}

	}


}