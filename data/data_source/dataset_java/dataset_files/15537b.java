public class GPTCloneBench  {

protected void layoutPlotChildren()  {
	
    super.layoutPlotChildren();
		
    getData().stream()
            .peek(this::handleDataSeries)
            .forEach(System.out::println);
		

	}


}