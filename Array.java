import java.util.Scanner;
public class Array{
	public static void main(String []args){
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int size =scanner.nextInt();
		int[] array= new int[size];
		for(int i=0;i<size;i++){
			System.out.print("Enter element "+(i+1)+": ");
			array[i]=scanner.nextInt();
		}
		System.out.print("Array Elements:");
		for(int i=0;i<size;i++){
			if (i==0){
				System.out.print(array[i]);
			}
			else{
				System.out.print(" "+array[i]);
			}
		}
		System.out.println();
		int ecount=0;
		int ocount=0;
		int max=array[0];
		int min=array[0];
		for (int i=0;i<size;i++){
			if(array[i]%2==0){
				ecount++;
			}
			else{
				ocount++;
			}
			if (array[i]>max){
				max=array[i];
			}
			if (array[i]<min){
				min=array[i];
			}
		}
		System.out.println("Even Count"+ecount);
		System.out.println("Odd Count"+ocount);
		System.out.println("max element"+max);
		System.out.println("min element"+min);
		
		boolean unic =true;
		for (int i=0;i<size;i++){
			for(int j=i+1;j<size;j++){
				if (array[i]==array[j]){
					unic= false;
					break;
				}
			}
			if (!unic) break;
		}
		if(unic){
			System.out.println("All element are unic");
		}
		else{
			System.out.println("Not Unic");
		}
		System.out.println("Enter element to search: ");
		int searchelement=scanner.nextInt();
		boolean found= false;
		for (int i=0;i<size;i++){
			if (array[i]==searchelement){
				System.out.println("Element found position"+(i+1));
				found=true;
				break;
			}
		}
		if (!found){
			System.out.println("Element not found");
		}
		scanner.close();
	}
	
}