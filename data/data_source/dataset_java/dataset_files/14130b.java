public class GPTCloneBench  {

public static void main(String...strings) {
	
    String numA = "108";
		
    String numB = "84";
		
    int res = 0;
		
    for(int i=0;
		i<numA.length();
		i++) {
		
        for(int j=0;
			j<numB.length();
			j++) {
			
            res += (int)(Math.pow(10,numA.length()+numB.length()-i-j-2)*(numA.charAt(i)-48) * (numB.charAt(j)-48));
				
        
			}
    
		}
    System.out.println(res);
		

	}


}