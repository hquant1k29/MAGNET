public class GPTCloneBench  {

public TextualGui [] getTextualGuis ()  {
	
    Components comps [] = getComponents ();
		
    List < TextualGui > list = new ArrayList < TextualGui > ();
		
    if (comps == null) return null;
		
    for (Component c : comps)  {
		
        if (c instanceof TextualGui)  {
			
            list.add (c);
				
        
			}
    
		}
    return list.toArray (new TextualGui [list.size ()]);
		

	}


}