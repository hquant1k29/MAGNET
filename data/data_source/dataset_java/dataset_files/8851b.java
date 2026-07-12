public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String [] inputData =  {
		"(A,Name1,200)", "(A,Name1,200)", "(R,Name1,200)", "(A,Name2,900)", "(A,Name2,500)"
		};
    List<Score> scoreDataList  = new ArrayList<>();
		
    for(String scoreSet: inputData)  {
		
        String trimmedScore = scoreSet.substring(1);
			
        int scoreIndex = trimmedScore.lastIndexOf("(");
			
        if(scoreIndex == trimmedScore.length() - 1)  {
			
            trimmedScore = trimmedScore.substring(0, trimmedScore.length() - 1);
				
        
			}
        String[] score = trimmedScore.split(",");
			
        scoreDataList.add(new Score(score[0], score[1], Double.valueOf(score[2])));
			
    
		}

	}


}