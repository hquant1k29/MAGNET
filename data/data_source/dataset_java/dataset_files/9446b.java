public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    List<Score> scoreDataList = new ArrayList<>();
		
    String inputString = "(A,Name1,200), (A,Name1,200), (R,Name1,200), (A,Name2,900), (A,Name2,500)";
		
    String[] data = inputString.split("\\),");
		
    for(String element: data)  {
		
        String temp = element;
			
        temp = temp.substring(1);
			
        
        int index = temp.lastIndexOf(')');
			
        if( index == temp.length() - 1)  {
			
            temp = temp.substring(0, temp.length()-1);
				
        
			}
        String[] score = temp.split(",");
			
        scoreDataList.add(new Score(score[0], score[1], Double.valueOf(score[2])));
			 
    
		}

	}


}