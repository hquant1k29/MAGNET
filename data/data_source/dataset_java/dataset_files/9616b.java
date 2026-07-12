public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    for (Series < String, Number > series : getData ())  {
		
        for (Data < String, Number > data : series.getData ())  {
			
            StackPane bar = (StackPane) data.getNode ();
				
            Label label = new Label (series.getName ());
				
            label.setRotate (90.0);
				
            if (!bar.getChildren ().contains (label))  {
				
                bar.getChildren ().add (label);
					
            
				} else  {
				
                ((Label) bar.getChildren ().get (0)).setText (series.getName ());
					
            
				}
        
			}
    
		}

	}


}