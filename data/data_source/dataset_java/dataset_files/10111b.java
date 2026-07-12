public class GPTCloneBench  {

  private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = new XSSFFont();
		
    fontNew.copyAttributes(fontOld);
		
    return fontNew;
		

	}


}