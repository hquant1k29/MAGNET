public class GPTCloneBench  {

public TerminalGui [] findTerminalGui ()  {
	
  List<TerminalGui> list = Arrays.stream(getComponents())
                                .filter(TerminalGui.class::isInstance)
                                .map(TerminalGui.class::cast)
                                .collect(Collectors.toList());
		
  return list.toArray(new TerminalGui[0]);
		

	}


}