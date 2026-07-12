public class GPTCloneBench  {

protected void layoutPlotChildren()  {
	
    super.layoutPlotChildren();
		
    getData().stream()
            .flatMap(series -> series.getData().stream().map(data -> Pair.of((StackPane) data.getNode(), series.getName())))
            .forEach(this::processNode);
		

	}


}