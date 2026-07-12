public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	
    List<TerminalGui> terminalList = new ArrayList<TerminalGui>();
		
    if (getComponents() == null) return null;
		
    Component[] comps = getComponents();
		
    for (Component c : comps)  {
		
        if (c instanceof TerminalGui)  {
			
            terminalList.add((TerminalGui) c);
				
        
			}
    
		}
    return terminalList.toArray(new TerminalGui[terminalList.size()]);
		

	}


}