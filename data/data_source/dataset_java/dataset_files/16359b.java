public class GPTCloneBench  {

public static void main (String [] args)  {
	
        String givenStr = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
        String searchStr = "ABC";
		
        int result = 0;
		
        while (givenStr.contains(searchStr))  {
		
        givenStr = givenStr.replaceFirst(searchStr,"");
			
        result++;
			
        
		}
        System.out.println(result);
		

	}


}