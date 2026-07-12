public class GPTCloneBench  {

public boolean isBalanced(String strExpression)  {
	
    char[] stack = new char[strExpression.length()];
		
    int head = 0;
		
    for (char c : strExpression.toCharArray())  {
		
        switch(c)  {
			
            case ' {
				':
            case '(':
            case '[':
                stack[head++] = c;
					
                break;
					
            case '
				}':
                if (head == 0 || stack[--head] != ' {
				') 
                    return false;
					
                break;
					
            case ')':
                if (head == 0 || stack[--head] != '(') 
                    return false;
					
                break;
					
            case ']':
                if (head == 0 || stack[--head] != '[') 
                    return false;
					
                break;
					
            default:
                return false;
					
        
				}
    
			}
    return head == 0;
			

		}


	}