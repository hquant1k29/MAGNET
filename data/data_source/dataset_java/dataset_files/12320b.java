public class GPTCloneBench  {

public TerminalGui[] setTerminalGui()  {
	
    Set<TerminalGui> terminalGuis = new HashSet<>();
		
    for (Component c : getComponents())  {
		
        if (c instanceof TerminalGui)
            terminalGuis.add((TerminalGui) c);
			
    
		}
    return terminalGuis.toArray(new TerminalGui[0]);
		

	}


}