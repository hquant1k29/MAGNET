public class Main {







	public static void main(String[]args) throws NumberFormatException, IOException{



//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));



		 BufferedReader br = new BufferedReader(new FileReader("input.in"));



		 PrintWriter out = new PrintWriter("output.txt");



		int t = Integer.parseInt(br.readLine());



		



		



		for(int i = 0;i<t;i++){



			String[]in = br.readLine().split(" ");



			



			int r = Integer.parseInt(in[0]);



			int c = Integer.parseInt(in[1]);



			int w = Integer.parseInt(in[2]);



			out.println("Case #"+(i+1)+": "+(int)(Math.ceil((c*1.0/w)) - 1 + w)*r);



			



			



		}



		



		br.close();



		out.close();



		



	}











}




