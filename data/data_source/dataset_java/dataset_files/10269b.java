public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	 
    List<TerminalGui> terminalGuis = new ArrayList<TerminalGui>();
		 
    for(Component comp : getComponents())  {
		 
        if(comp instanceof TerminalGui)  {
			 
            terminalGuis.add((TerminalGui) comp);
				 
        
			} 
    
		} 
    return terminalGuis.toArray(new TerminalGui[terminalGuis.size()]);
		 

	} 


}