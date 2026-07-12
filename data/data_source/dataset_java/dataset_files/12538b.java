public class GPTCloneBench  {

 public int solution(int N)  {
	
    int result = 0;
		
    for (;
		 N > 0;
		 N >>= 1)
        if ((N & 1) == 1)
            for (int temp = 0;
		 N > 0 && (N & 1) == 0;
		 N >>= 1, temp++)
                result = Math.max(result, temp);
		
    return result;
		

	}


}