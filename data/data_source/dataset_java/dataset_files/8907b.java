public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int m = P.length;
		
    int[] output = new int[m];
		
    char[] seq = S.toCharArray();
		
    int[][] cumulative = new int[4][seq.length + 1];
		    for (int i = 0;
		 i < seq.length;
		 i++)  {
		
        if (i > 0)
            for (int x = 0;
			 x < 4;
			 x++)
                cumulative[x][i + 1] = cumulative[x][i];
			
        switch (seq[i])  {
			
            case 'A':
                cumulative[0][i + 1]++;
				
                break;
				
            case 'C':
                cumulative[1][i + 1]++;
				
                break;
				
            case 'G':
                cumulative[2][i + 1]++;
				
                break;
				
            case 'T':
                cumulative[3][i + 1]++;
				
                break;
				
        
			}
    
		}
    for (int i = 0;
		 i < m;
		 i++)
        for (int x = 0;
		 x < 4;
		 x++)
            if ((cumulative[x][Q[i] + 1] - cumulative[x][P[i]]) > 0)  {
		
                output[i] = x + 1;
			
                break;
			
            
		}    return output;
		

	}


}