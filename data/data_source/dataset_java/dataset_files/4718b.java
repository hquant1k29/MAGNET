public class GPTCloneBench  {

public TerminalGui [] getTerminalGuis ()  {
	
    Components comps [] = getComponents ();
		
    Vector < TerminalGui > vector = new Vector < TerminalGui > ();
		
    if (comps == null) return null;
		
    for (Component c : comps)  {
		
        if (c instanceof TerminalGui)  {
			
            vector.add (c);
				
        
			}
    
		}
    return vector.toArray (new TerminalGui [vector.size ()]);
		

	}


}