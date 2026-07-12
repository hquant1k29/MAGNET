public class GPTCloneBench  {

  
public static void main (String[] args)  {
	
    String str = "AAABBBCC";
		
    StringBuilder sb = new StringBuilder();
		
    for (int i=0;
		 i<str.length();
		 i++)  {
		
        sb.append(str.charAt(i)+"1");
			
    
		}
    System.out.println(sb.toString());
		

	}


}