package arrayBasic1230;

public class AarrayPractice {

	public static void main(String[] args) {
//		String myArray[] = new String[4];
		String myArray[] = {"java","abc", "JD","AI"};
		for (int i = 0; i<myArray.length; i++) {
			System.out.println(myArray[i]);
		}
		
		int a;
//		System.out.println(a); //a is local variable and not declared.
		
//		What is logical error
		
		System.out.println("Printing String array using forEach loop");
		for(String each: myArray) {
			System.out.println(each);
		}
	}

}
