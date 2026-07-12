public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String x = "108", y = "84";
		
    int total = 0;
		
    for (char i : x.toCharArray())  {
		
        for (char j : y.toCharArray())  {
			
            total += (i-48)*(j-48)*Math.pow(10,(x.length()+y.length())-(x.indexOf(i)+y.indexOf(j)+2));
				
        
			}
    
		}
    System.out.println(total);
		

	}


}