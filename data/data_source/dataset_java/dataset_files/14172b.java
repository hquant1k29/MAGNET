public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
   int j = 0;
		
   for (int i : k) 
      if (i % 2 != 0)
         k[j++] = i;
		
   for (;
		 j < n;
		 j++)
      k[j] = 0;
		

	}


}