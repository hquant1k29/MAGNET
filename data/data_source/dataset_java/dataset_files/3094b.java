public class GPTCloneBench  {

public TerminalGui [] getTerminalGuis ()  {
	
    Components comps [] = getComponents ();
		
    LinkedList < TerminalGui > linkedList = new LinkedList < TerminalGui > ();
		
    if (comps == null) return null;
		
    for (Component c : comps)  {
		
        if (c instanceof TerminalGui)  {
			
            linkedList.add (c);
				
        
			}
    
		}
    return linkedList.toArray (new TerminalGui [linkedList.size ()]);
		

	}


}