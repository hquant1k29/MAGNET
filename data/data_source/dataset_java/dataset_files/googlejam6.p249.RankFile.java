public class RankFile {



	public static void main(String[] args){



		Scanner in = new Scanner(System.in);



		



		int i, j, k, C = in.nextInt(), N, num; StringJoiner joiner;



		Set<Integer> set = new HashSet<>(); List<Integer> list;



		for(i = 1; i <= C; i++){



			N = in.nextInt(); set.clear();



			for(j = 0; j < 2* N-1; j++){



				for(k = 0; k < N; k++){



					num = in.nextInt();



					if(set.contains(num))



						set.remove(num);



					else set.add(num);



				}



			}



			list = new ArrayList<>(set);



			Collections.sort(list);



			System.out.print("Case #" + i + ": ");



			



			joiner = new StringJoiner(" ");



			for(int nn : list) joiner.add(Integer.toString(nn));



			System.out.println(joiner.toString());



		}



		in.close();



	}



}
