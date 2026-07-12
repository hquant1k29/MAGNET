public class GPTCloneBench  {

 public int solution(int N)  {
	
    int result = 0, temp;
		
    for (;
		 N > 0;
		 N >>= 1)  {
		
        for (temp = 0;
			 N > 0 && (N & 1) == 0;
			 N >>= 1, ++temp);
			
        result = temp > result ? temp : result;
			
    
		}
    return result;
		

	}


}