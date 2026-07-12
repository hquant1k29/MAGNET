public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    setStyleDetails(styleNew, styleOld);
		
    storeStyle(hash, styleNew);
		

	}


}