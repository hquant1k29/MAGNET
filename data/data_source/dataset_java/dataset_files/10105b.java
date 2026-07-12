public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    for (Series series : getData ())  {
		
        for (Data data : series.getData ())  {
			
            StackPane bar = (StackPane) data.getNode ();
				
            Label label = findLabel(bar);
				
            if (label == null)  {
				
                bar.getChildren ().add (createLabel (series.getName (), 90.0));
					
            
				} else  {
				
                label.setText (series.getName ());
					
            
				}
        
			}
    
		}

	}


}