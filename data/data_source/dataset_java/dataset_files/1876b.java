public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String charSeq = "ABC";
		
    String str = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    Integer count = 0;
		
    Integer idx = str.indexOf (charSeq);
		
    while (idx != - 1)  {
		
        count ++;
			
        str = str.substring (idx + charSeq.length ());
			
        idx = str.indexOf (charSeq);
			
    
		}
    System.out.println ("" + count);
		

	}


}