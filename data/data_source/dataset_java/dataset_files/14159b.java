public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    int count;
		
    StringBuilder sb=new StringBuilder();
		
    while (!s.isEmpty())  {
		
        count = s.length() - s.replace(Character.toString(s.charAt(0)), "").length();
			
        sb.append(s.charAt(0)).append(count);
			
        s = s.replace(Character.toString(s.charAt(0)), "");
			
    
		}
    System.out.println(sb);
		

	}


}