public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    ArrayList <Integer> countsArr = new ArrayList<>();
		
    char[] ch = binaryStr.toCharArray();
		
    int count = 0;
		
    for(int i=0;
		i<ch.length;
		i++) {
		
        if(ch[i]=='0') {
			
            count++;
				
        
			}else {
			
            countsArr.add(count);
				
            count = 0;
				
        
			}
    
		}
    System.out.println(countsArr.toString());
		
    for (int each : countsArr)  {
		
        gap = each > gap ? each : gap;
			
    
		}
    return gap;
		

	}


}