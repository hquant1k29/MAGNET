public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    getData ().forEach(series ->  {
		
        series.getData ().forEach(data ->  {
			
            StackPane bar = (StackPane) data.getNode ();
				
            Label label = findLabel(bar);
				
            if (label == null)  {
				
                bar.getChildren ().add (createLabel (series.getName (), 90.0));
					
            
				} else  {
				
                label.setText (series.getName ());
					
            
				}
        
			});
			
    
		});
		

	}


}