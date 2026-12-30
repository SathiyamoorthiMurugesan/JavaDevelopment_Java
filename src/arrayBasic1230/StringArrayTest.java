package arrayBasic1230;

public class StringArrayTest {

	public static void main(String[] args) {
		String myArray[] = {"Karthick", "Priya", "Mahesh", "Anil"};
		int flag = 0;
		for (String eachName : myArray) {
			if(eachName.equals("Mahesh1"))
				System.out.println("Welcome "+ eachName);
				flag = 1;
//			else
//				System.out.println("Wrong username");
		}
		if(flag == 0)
			System.out.println("Wrong username");
	}

}
