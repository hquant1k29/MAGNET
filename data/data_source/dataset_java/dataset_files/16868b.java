public class GPTCloneBench  {

 protected void sublayout (int maxWidth, int maxHeight)  {
	
    Field currField = this.getField (0);
		
    int[] positions = getPositionsForScreen(ScreenConfig.getInstance().getScreen());
		
    setPositionChild (currField, positions[0], positions[1]);
		
    layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}