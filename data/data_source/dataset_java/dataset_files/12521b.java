public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    for (Series < String, Number > series : getData ())  {
		
        series.getData().stream().map(data -> (StackPane) data.getNode())
                .forEach(this::processNode);
			
    
		}

	}


}