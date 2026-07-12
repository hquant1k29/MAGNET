public class GPTCloneBench  {

public static void shuffleArray(int[] array) 
 {
	 
   int n = array.length;
		 
   for (int i = 0;
		 i < n;
		 i++) 
    {
		 
     int r = i + (int)(Math.random() * (n - i));
			 
     int temp = array[r];
			 
     array[r] = array[i];
			 
     array[i] = temp;
			 
   
		} 

	} 


}