public class GPTCloneBench  {

 protected void sublayout (int maxWidth, int maxHeight)  {
	
    if (ScreenConfig.getInstance().getScreen() != ScreenConfig.SCREEN_320_240) {
		
        ScreenConfig.getInstance().setScreen(ScreenConfig.SCREEN_480_360);
			 
    
		}
    setPositionChild (this.getField (0), 5, 3);
		
    layoutChild (this.getField (0), this.getField (0).getPreferredWidth (), this.getField(0).getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}