public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    getData().stream()
            .map(series -> series.getData().stream().map(data -> (StackPane) data.getNode())
                    .collect(Collectors.toList()))
            .forEach(this::processNodes);
		

	}


}