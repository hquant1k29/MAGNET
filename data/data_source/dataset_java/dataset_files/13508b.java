public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    modifyStyleProperties(styleNew, styleOld);
		
    addStyleToMap(hash, styleNew);
		

	}


}