package arrayBasic1230;

public class Demo {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40};
		
		int total = 0;
		
		for (int eachNumber : arr) {
//			total = eachNumber+total;
			total += eachNumber;
		}
		System.out.println(total);
		
		int[] squareArray = new int[4];
		
		for (int i=0; i<arr.length; i++) {
//			squareArray[i] = arr[i]*arr[i];
			squareArray[i] = (int) (Math.pow(arr[i], 2));
		}
		
		
		System.out.println("Squareroot array");
		for (int i : squareArray) {
			System.out.println(i);
		}
		
	}
	
	public static void main2(String[] args) {
		 int[] arr = new int[] {1,2,3,4};
		 int[] newArr=new int[4];
		 for (int i = 0; i < newArr.length; i++) {
		    newArr[i]=arr[i]*arr[i];
		   }
		 for (int j : newArr) {
		    System.out.println(j);
		   }
	}

}
