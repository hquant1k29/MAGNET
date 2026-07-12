public class GPTCloneBench  {

  public static boolean isBalanced (String brackets)  {
	
    ArrayList<Character> list = new ArrayList<>();
		
    list.add('(');
		
    list.add(')');
		
    list.add('[');
		
    list.add(']');
		
    list.add(' {
		');
			
    list.add('
		}');
		    if(brackets.length() % 2 != 0)  {
		
        return false;
			
    
		}     int counter = 0;
		    for(int i = 0;
		 i < brackets.length();
		 i++)  {
		
        char ch = brackets.charAt(i);
			
        if(list.contains(ch))  {
			
            counter++;
				
        if(counter % 2 != 0)  {
				
            return false;
					
        
				}
       
			}
    
		}
    return true;
		

	}


}