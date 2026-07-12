public class GPTCloneBench  {

 public boolean isBalanced(String str)  {
	
    Map<Character, Character> balanceMap = new HashMap<>();
		
    balanceMap.put('(', ')');
		
    balanceMap.put('[', ']');
		
    balanceMap.put(' {
		', '
		}');
		
    Stack<Character> brackets = new Stack<>();
		    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        if (balanceMap.containsKey(str.charAt(i)))
            brackets.push(str.charAt(i));
			
        else if (balanceMap.containsValue(str.charAt(i)))
            if (brackets.empty() || balanceMap.get(brackets.pop()) != str.charAt(i)) return false;
			
    
		}    if (brackets.empty()) return true;
		
    return false;
		

	}


}