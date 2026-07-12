public class GPTCloneBench  {

 public static void main(String[] args) throws IOException  {
	
    Path source = Paths.get("/path/to/source/dir");
		
    Path destination = Paths.get("/path/to/dest/dir");
		
    List<Path> sources = Files.walk(source).collect(Collectors.toList());
		
    List<Path> destinations = sources.stream()
            .map(src -> source.relativize(src))
            .map(dest -> destination.resolve(dest))
            .collect(Collectors.toList());
		
    IntStream.range(0, sources.size())
            .forEach(x -> copy(sources.get(x), destinations.get(x)));
		

	}


}