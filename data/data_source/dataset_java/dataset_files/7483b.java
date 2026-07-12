public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    int idx = str.indexOf("is");
		
    while (idx != -1)  {
		
        count++;
			
        idx = str.indexOf("is", idx + 1);
			
    
		} 
    System.out.println (count);
		

	}


}