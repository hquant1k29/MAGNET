public class GPTCloneBench  {

 public static void main(String ...args)  {
	
    String a = "108";
		
    String b = "84";
		
    int rz = 0;
		
    for(char i : a.toCharArray())  {
		
        for(char j : b.toCharArray())  {
			
            rz += (i - '0') * (j - '0') * Math.pow(10, a.length()+b.length()-a.indexOf(i)-b.indexOf(j)-2);
				
        
			}
    
		}
    System.out.println (rz);
		

	}


}