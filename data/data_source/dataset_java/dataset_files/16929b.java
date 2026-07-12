public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    Arrays.stream(path.listFiles()).filter(File::isDirectory).forEach(this::deleteRecursive);
		
    Arrays.stream(path.listFiles()).forEach(File::delete);
		
    path.delete();
		

	}


}