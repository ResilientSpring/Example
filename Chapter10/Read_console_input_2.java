import java.io.*;

public class Read_console_input_2 {
	
	public static void main(String[] args) throws IOException {
		
		byte data[] = new byte[20];
		
		System.out.println("Enter some characters.");
		System.in.read(data);  // Read an array of bytes from the keyboard. 
		System.out.println("You entered: ");
		
		for (int i = 0; i < data.length; i++) {
			System.out.print((char) data[i]);
		}
		

	}

}
