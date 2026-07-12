public class GPTCloneBench  {

 public static void main (String [ ] args)  {
	
    String valueOne = "108";
		
    String valueTwo = "84";
		
    int calculation = 0;
		
    for (char i : valueOne.toCharArray())  {
		
        for (char j : valueTwo.toCharArray())  {
			
            calculation += (i-48)*(j-48)*Math.pow(10,(valueOne.length()+valueTwo.length())-(valueOne.indexOf(i)+valueTwo.indexOf(j)+2));
				
        
			}
    
		}
    System.out.println(calculation);
		

	}


}