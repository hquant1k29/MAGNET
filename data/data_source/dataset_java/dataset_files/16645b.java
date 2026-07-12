public class GPTCloneBench  {

public void filter (String [] words, String text)  {
	
    if (Arrays.binarySearch(words, text.toLowerCase()) >= 0)  {
		
        System.out.println(text);
			
    
		}

	}


}