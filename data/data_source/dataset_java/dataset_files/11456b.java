public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
   int counter = 0;
		
   for (int a : k)
      if (a % 2 == 1)
         k[counter++] = a;
		
   Arrays.fill(k, counter, n, 0);
		

	}


}