public class GPTCloneBench  {

void main()  {
	
	int[] large = new int[10];
		
	int[] array = getInputArray();
		
	for (int i=0;
		 i< array.length;
		 i++) {
		
	   large[i] = getMax(array);
			
	
		}
	System.out.println("Largest 5 is: " + 
	                    Arrays.toString(large));
		

	}


}