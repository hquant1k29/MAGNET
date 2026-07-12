public class GPTCloneBench  {

public TerminalGui [] extractTerminalGui ()  {
	
      Component [] comps = getComponents ();
		
      Queue < TerminalGui > queue = new ArrayDeque <>();
		
      for (Component c : comps)  {
		
        if (c instanceof TerminalGui)  {
			
          queue.add ((TerminalGui) c);
				
        
			}
      
		}
      TerminalGui [] terminalGuis = new TerminalGui [queue.size()];
		
      return queue.toArray (terminalGuis);
		

	}


}