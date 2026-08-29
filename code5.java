package d9;
import java.util.*;
public class code5 {

		public static void main(String[] args) {
			String[] names= {
					"Ravi",
					"Rahul",
					"Anand",
					"Rakesh",
					"Raj"
			};
			String search="Ra";
			ArrayList<String> result=new ArrayList<>();
			for(String name: names) {
				if(name.contains(search)) {
					result.add(name);
				}
			}
			System.out.println("Search results:");
			for(String name:result) {
				System.out.println(name);
			}
		}

	}

