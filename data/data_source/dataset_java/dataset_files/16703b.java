public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    ArrayList <Integer> zeroCount = new ArrayList<>();
		
    char[] ch = binaryStr.toCharArray();
		
    int count = 0;
		
    for(int i=0;
		i<ch.length;
		i++) {
		
        if(ch[i]=='0') {
			
            count++;
				
        
			}else {
			
            zeroCount.add(count);
				
            count = 0;
				
        
			}
    
		}
    System.out.println(zeroCount.toString());
		
    for(int zero : zeroCount) {
		
        gap = zero > gap ? zero : gap;
			
    
		}
    return gap;
		

	}


}