public class GPTCloneBench  {

public static void main (String [] args)  {
	
    try  {
		
        Vector<String> sentences = null;
			
        sentences = new Vector<String>();
			
        sentences.add("Peter and Patti are my classmates.");
			
        sentences.add("Peter and Patti are my classmates.");
			
        sentences.add("Patti and Peter are my classmates.");
			
        sentences.add("Rachel and Rob are not my classmates.");
			
        sentences.add("Some totally different sentence.");
			
        wordAnalyser(sentences);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}