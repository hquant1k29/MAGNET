public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook) throws SAXException, ParserConfigurationException, IOException  {
	
    DefaultHandler handler = getCommentHandler(workbook);
		
    SAXParser saxParser = getSAXParser();
		
    sxParser.parse(new InputSource(in), handler);
		

	}


}