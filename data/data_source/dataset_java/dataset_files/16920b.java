public class GPTCloneBench  {

public static void main(String[] args)  {
	
    char[] chArr = "AAABBBCC".toCharArray();
		
    int count = 1;
		
    StringBuilder sb = new StringBuilder();
		
    char prev = chArr[0];
		
    for(int i = 1;
		 i < chArr.length;
		 i++)  {
		
        if(prev == chArr[i])
            count++;
			
        else  {
			
            sb.append(prev + "" + count);
				
            prev = chArr[i];
				
            count = 1;
				
        
			}
    
		}
    sb
        .append(prev + "" + count)
        .chars()
        .forEach(i -> System.out.print((char)i));
		

	}


}