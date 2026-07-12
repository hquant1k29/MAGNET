public class GPTCloneBench  {

protected void layoutPlotChildren()  {
	
    super.layoutPlotChildren();
		
    getData().stream()
            .flatMap(series -> series.getData().stream().map(data -> new AbstractMap.SimpleEntry<>((StackPane) data.getNode(), series.getName())))
            .forEach(this::processNode);
		

	}


}