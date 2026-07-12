public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	
    List<TerminalGui> terminalGuiList = new ArrayList<TerminalGui>();
		 
    Components comps = getComponents();
		 
    if(comps == null) return null;
		 
    for (Component c : comps.getComponents())  {
		 
        if (c instanceof TerminalGui)  {
			 
            terminalGuiList.add((TerminalGui) c);
				 
        
			} 
    
		} 
    return terminalGuiList.toArray(new TerminalGui[terminalGuiList.size()]);
		 

	} 


}