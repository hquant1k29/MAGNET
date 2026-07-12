public class GPTCloneBench  {

protected void sublayout (int maxWidth, int maxHeight)  {
	
    int currX = 0;
		
    int currY = 0;
		
    Field currField = this.getField (0);
		
    switch (ScreenConfig.getInstance ().getScreen ())  {
		
        case ScreenConfig.SCREEN_320_240 :
            setPositionChild (currField, 5, 3);
			
            break;
			
        case ScreenConfig.SCREEN_480_360 :
        case ScreenConfig.SCREEN_480_320 :
            setPositionChild (currField, 5, 1);
			
            break;
			
    
		}
    layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}