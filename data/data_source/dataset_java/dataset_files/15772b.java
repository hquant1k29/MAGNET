public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String str = "aaabbbbbaccc";
		
    int counter;
		
    String result = "";
		
    while (!str.equals(""))  {
		
        counter = 1;
			
        char c = str.charAt(0);
			
        str = str.substring(1);
			
        while (str.indexOf(c) != -1)  {
			
            counter++;
				
            str = str.replaceFirst(Character.toString(c), "");
				
        
			}
        result = result + c + counter;
			
    
		}
    System.out.println("result is = "+result);
		

	}


}