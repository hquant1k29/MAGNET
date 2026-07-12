public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
   int index = 0;
		
   for (int i = 0;
		 i < n;
		 i++)
      if (k[i] % 2 != 0)
         k[index++] = k[i];
		
   for(;
		index < n;
		 index++)
      k[index] = 0;
		

	}


}