public class GPTCloneBench  {

 public String toString()  {
	
    StringBuilder sb = new StringBuilder("--------" + v + "\n" + "--------" + w + "\n");
		
    for (int i = 0;
		 i < bList.size();
		 i++)  {
		
        sb.append(bList.get(i) + "\n");
			
    
		}
    return sb.toString();
		

	}


}