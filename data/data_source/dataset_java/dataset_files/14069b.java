public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
   for(int i = 0;
		 i < n;
		 i++)
      k[i] = (k[i] % 2 != 0) ? k[i] : 0;
		
   Arrays.sort(k);
		

	}


}