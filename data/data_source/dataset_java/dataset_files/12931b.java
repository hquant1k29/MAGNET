public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
    int counter = 0;
		
    int i = 0;
		
    while (i < n)  {
		
        if (k[i] % 2 != 0)
            k[counter++] = k[i];
			
        i++;
			
    
		}
    while (counter < n)
        k[counter++] = 0;
		

	}


}