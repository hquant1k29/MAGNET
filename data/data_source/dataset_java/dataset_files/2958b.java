public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    try  {
		
        LinkedList < String > sentences = null;
			
        sentences = new LinkedList < String > ();
			
        sentences.addFirst ("Mary and Meera are my classmates.");
			
        sentences.addLast ("Mary and Meera are my classmates.");
			
        sentences.add ("Meera and Mary are my classmates.");
			
        sentences.add ("Alice and Bobe are not my classmates.");
			
        sentences.add ("Some totally different sentence.");
			
        wordAnalyser (sentences);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}