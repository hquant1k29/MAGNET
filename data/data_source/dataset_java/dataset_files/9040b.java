public class GPTCloneBench  {

public TerminalGui[] getTerminalGuis()  {
	 
    List<TerminalGui> terminalGuiList = new ArrayList<TerminalGui>();
		 
    Component[] components = getComponents();
		 
    if (components == null) return null;
		 
    for (Component c : components)  {
		 
        if (c instanceof TerminalGui) terminalGuiList.add((TerminalGui) c);
			 
    
		} 
    return terminalGuiList.toArray(new TerminalGui[terminalGuiList.size()]);
		 

	} 


}