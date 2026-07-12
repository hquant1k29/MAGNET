public class GPTCloneBench  {

protected void sublayout (int maxWidth, int maxHeight)  {
	
    Field currField;
		
    currField = this.getField (0);
		
    switch (ScreenConfig.getInstance ().getScreen ())  {
		
        case ScreenConfig.SCREEN_320_240 :
            this.setPositionChild (currField, 5, 3);
			
            break;
			
        case ScreenConfig.SCREEN_480_360 :
        case ScreenConfig.SCREEN_480_320 :
            this.setPositionChild (currField, 5, 1);
			
            break;
			
    
		}
    this.layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		

	}


}