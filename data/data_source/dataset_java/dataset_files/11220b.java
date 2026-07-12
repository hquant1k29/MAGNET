public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int cnt = 0;
		
    for (int i = 1;
		 i < f.length;
		 i ++)  {
		
        if (f [i] == 0) cnt++;
			
    
		}
    return cnt;
		

	}


}