public class GPTCloneBench  {

public String nthShortWord( String [] words, int n  )  {
	
    for ( String word : words )  {
		
        if ( word.length() <= 3 && --n == 0 ) return word;
			
    
		}
    return "notFound";
		

	}


}