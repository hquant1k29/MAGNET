public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length();
		
    int count = 1;
		
    StringBuilder sb = new StringBuilder();
		
    for (int j = 0;
		 j < length;
		 j++)  {
		
        sb.append(str.charAt(j) + String.format("%02d", count++));
			
        count = (j != length - 1 && str.charAt(j) == str.charAt(j + 1)) ? count : 1;
			
    
		}
    System.out.println(sb.toString());
		

	}


}