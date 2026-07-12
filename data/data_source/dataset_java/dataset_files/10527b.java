public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String input = "(A,Name1,200),(A,Name1,200),(R,Name1,200),(A,Name2,900),(A,Name2,500)";
		
    String[] scoreSets = input.split("\\),\\(");
		
    List<Score> scoreList = new ArrayList<>();
		
    for(String score : scoreSets) {
		
        String[] tokens = score.replaceAll("[()]", "").split(",");
			
        scoreList.add(new Score(tokens[0],tokens[1], Double.parseDouble(tokens[2])));
			
    
		}

	}


}