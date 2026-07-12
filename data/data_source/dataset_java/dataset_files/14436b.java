public class GPTCloneBench  {

 public TerminalGui[] getTerminalGuis()  {
	 
    List<TerminalGui> terminals = new ArrayList<TerminalGui>();
		 
    Component[] components = getComponents();
		 
    if(components == null) return new TerminalGui[0];
		 
    for(Component c : components)  {
		 
        if(c instanceof TerminalGui) terminals.add((TerminalGui) c);
			 
    
		} 
    return terminals.toArray(new TerminalGui[terminals.size()]);
		 

	} 


}