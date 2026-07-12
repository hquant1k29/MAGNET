public class GPTCloneBench  {

public static void main (String args[])  {
	
    String s = "my name is khan";
		
    String arr [] = s.split ("\\s");
		
    String w = "";
		
    for (String v : arr)  {
		
        String f = v.substring (0, 1);
			
        String s_after = v.substring (1);
			
        w += f.toUpperCase () + s_after + " ";
			
    
		}
    System.out.println (w);
		

	}


}