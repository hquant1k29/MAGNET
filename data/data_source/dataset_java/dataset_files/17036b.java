public class GPTCloneBench  {

public TerminalGui[] arrangeTerminalGui()  {
	
    List<TerminalGui> terminalGuis = new ArrayList<>();
		
    for (Component c : getComponents())  {
		
        if (c instanceof TerminalGui)
            terminalGuis.add((TerminalGui) c);
			
    
		}
    return terminalGuis.toArray(new TerminalGui[0]);
		

	}


}