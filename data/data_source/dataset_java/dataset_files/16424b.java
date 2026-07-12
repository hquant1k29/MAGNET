public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int len = P.length;
		
    int[] result = new int[len];
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        String sub = S.substring(P[i], Q[i] + 1);
			
        if (sub.indexOf("A") != -1)
            result[i] = 1;
			
        else if (sub.indexOf("C") != -1)
            result[i] = 2;
			
        else if (sub.indexOf("G") != -1)
            result[i] = 3;
			
        else
            result[i] = 4;
			
    
		}
    return result;
		

	}


}