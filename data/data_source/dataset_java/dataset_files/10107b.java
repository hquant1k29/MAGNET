public class GPTCloneBench  {

protected void sublayout (int maxWidth, int maxHeight)  {
	
    Field currField = getField (0);
		
    Pair<Integer, Integer> positions = getPositions(ScreenConfig.getInstance ().getScreen ());
		
    setPositionChild (currField, positions.first, positions.second);
		
    layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}