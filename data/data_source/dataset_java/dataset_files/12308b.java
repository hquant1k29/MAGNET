public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    int[] time = new int[X + 1];
		
    Arrays.fill(time, -1);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (time[A[i]] == -1) time[A[i]] = i;
			
    
		}
    Arrays.sort(time);
		
    return time[0] == -1 ? -1 : time[X];
		

	}


}