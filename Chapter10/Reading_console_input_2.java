import java.io.*;

public class Reading_console_input_2 {

	public static void main(String[] args) throws IOException {
		
		byte data[] = new byte[10];
		
		System.out.println("Enter some characters: ");
		
		int n = System.in.read(data);
		
		System.out.print("You entered: ");
		
		for(int i = 0; i < data.length; i++) {
			System.out.print(data[i]);
		}
		
		System.out.println();
		System.out.println("The total number of bytes read into the buffer: " + n);

	}

}
