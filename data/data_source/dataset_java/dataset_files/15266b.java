public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    char[] sequence = S.toCharArray();
		
    int[][] cumulativeData = new int[4][sequence.length + 1];
		
    
    for (int i = 0;
		 i < sequence.length;
		 i++)  {
		
        if (i > 0)
            for (int j = 0;
			 j < 4;
			 j++)
                cumulativeData[j][i + 1] = cumulativeData[j][i];
			
    
        if (sequence[i] == 'A')
            cumulativeData[0][i + 1]++;
			
        if (sequence[i] == 'C')
            cumulativeData[1][i + 1]++;
			
        if (sequence[i] == 'G')
            cumulativeData[2][i + 1]++;
			
        if (sequence[i] == 'T')
            cumulativeData[3][i + 1]++;
			
    
		}    for (int i = 0;
		 i < P.length;
		 i++)
        for (int j = 0;
		 j < 4;
		 j++)
            if ((cumulativeData[j][Q[i] + 1] - cumulativeData[j][P[i]]) > 0)  {
		
                result[i] = j + 1;
			
                break;
			
            
		}    return result;
		

	}


}