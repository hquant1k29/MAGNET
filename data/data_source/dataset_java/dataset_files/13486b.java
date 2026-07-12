public class GPTCloneBench  {

 public int [] solution(String S, int [] P, int [] Q)  {
	
    char [] chars = S.toCharArray();
		
    int [] map = new int[chars.length];
		
    for (int i = 0;
		 i < chars.length;
		 i++) map[i] = characterMapping.get(chars[i]);
		
    
    int [] resultArray = new int [P.length];
		
    for (int j = 0;
		 j < P.length;
		 j++)  {
		
        resultArray[j] = (P[j] == Q[j]) ? map[P[j]] : IntStream.rangeClosed(P[j], Q[j]).map(k -> map[k]).min().getAsInt();
			
    
		}
    return resultArray;
		

	}


}