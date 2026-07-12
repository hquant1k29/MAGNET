public class GPTCloneBench  {

 public static void main(String[] args)  {
	
   String inputString = "(A,Name1,200), (A,Name1,200), (R,Name1,200), (A,Name2,900), (A,Name2,500)";
		
   String[] splitInputString = inputString.split("\\),");
		
   List<Score> scorerDataList  = new ArrayList<>();
		
   for(String scorer : splitInputString)  {
		 
       scorer = scorer.trim();
			
       int closeBraceLocator = scorer.indexOf(")");
			
       if(closeBraceLocator == scorer.length() - 1)  {
			
           scorer = scorer.substring(1, scorer.length() - 1);
				
       
			}
       String[] splitScorer = scorer.split(",");
			 
       scorerDataList.add(new Score(splitScorer[0], splitScorer[1], Double.valueOf(splitScorer[2])));
			
   
		}

	}


}