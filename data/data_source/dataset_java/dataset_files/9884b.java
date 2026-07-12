public class GPTCloneBench  {

public int [] resolve (String S, int [] P, int [] Q)  {
	
    char [] c = S.toCharArray();
		
    int [] integer = new int[c.length];
		
    for (int iter = 0;
		 iter < c.length;
		 ++iter) 
        integer[iter] = characterMapping.get(c[iter]);
		
    int [] finalResult = new int [P.length];
		
    for (int iter = 0;
		 iter < P.length;
		 ++iter)  {
		
        if (P[iter] == Q[iter])  {
			
            finalResult[iter] = integer[P[iter]];
				
            break;
				
        
			}
        int [] subArr = Arrays.copyOfRange(integer, P[iter], Q[iter]+1);
			
        int minVal = minimum(subArr);
			
        finalResult[iter] = minVal;
			
    
		}
    return finalResult;
		

	}


}