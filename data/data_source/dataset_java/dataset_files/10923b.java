public class GPTCloneBench  {

public void bubbleSort(int numArray[]) {
	
   int n = numArray.length;
		
   IntStream.range(0, n-1)
     .flatmap(i -> IntStream.range(0,n-i-1))
     .filter(j -> numArray[j] > numArray[j+1])
     .forEach(j ->  {
		
        int temp = numArray[j];
			
        numArray[j] = numArray[j+1];
			
        numArray[j+1] = temp;
			
     
		});
		

	}


}