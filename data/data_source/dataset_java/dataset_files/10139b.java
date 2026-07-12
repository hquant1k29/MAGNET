public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString(N);
		
    List<Integer> countList = new ArrayList<>();
		
    char[] ch = binaryStr.toCharArray();
		
    int count = 0;
		
    for(int i=0;
		 i<ch.length;
		 i++)  {
		
        if(ch[i] == '0')  {
			
            count++;
				
        
			}
        else  {
			
            countList.add(count);
				
            count = 0;
				
        
			}
    
		}
    System.out.println(countList.toString());
		
    gap = Collections.max(countList);
		
    return gap;
		
    

	}


}