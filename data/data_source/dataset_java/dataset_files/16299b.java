public class GPTCloneBench  {

 public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    Stack<Character> s = new Stack<>();
		
    Queue<Character> q = new LinkedList<>();
		
    for (char c : str.toCharArray())  {
		
        s.push(c);
			
        q.add(c);
			
    
		}
    while (! s.isEmpty())  {
		
        if (s.pop() != q.remove())  {
			
            return false;
				
        
			}
    
		}
     return true;
		

	}


}