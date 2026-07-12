public class GPTCloneBench  {

protected void layoutPlotChildren()  {
	
    super.layoutPlotChildren();
		
    getData().forEach(series -> series.getData().forEach(data -> processNode((StackPane) data.getNode(), series.getName())));
		

	}


}