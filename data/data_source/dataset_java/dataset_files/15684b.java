public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String[] scoresInput =  {
		"(A,Name1,200)", "(A,Name1,200)", "(R,Name1,200)", "(A,Name2,900)", "(A,Name2,500)"
		};
    List<Score> scoresList = new ArrayList<>();
		 
    for (String score : scoresInput)  {
		
        String trimmedScore = score.substring(1);
			
        int scoreIndex = trimmedScore.lastIndexOf("(");
			
        if(scoreIndex == trimmedScore.length() - 1) 
            trimmedScore = trimmedScore.substring(0, trimmedScore.length() - 1);
			 
        String[] splitSets = trimmedScore.trim().split(",");
			
        scoresList.add(new Score(splitSets[0], splitSets[1], Double.valueOf(splitSets[2])));
			
    
		}

	}


}