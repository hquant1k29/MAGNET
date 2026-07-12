public class GPTCloneBench  {

protected void layoutPlotChildren ()  {
	
    super.layoutPlotChildren ();
		
    Iterator<Series<String, Number>> seriesIterator = getData ().iterator();
		
    while(seriesIterator.hasNext()) {
		
        Iterator<Data<String, Number>> dataIterator = seriesIterator.next().getData().iterator();
			
        while(dataIterator.hasNext()) {
			
            processNode((StackPane) dataIterator.next().getNode());
				
        
			}
    
		}

	}


}