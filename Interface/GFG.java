import java.io.*;

public class GFG{
public static void main(String args[])throws IOException{
  //initially assign null to object for
  // reading and writing to file
  
  FileInputStream sourceStream = null;
  FileOutputStream targetStream = null;
  
  try{
    sourceStream = new FileInputStream("/Users/mayanksolanki/Desktop/demo.rtf");
	targetStream = new FileOutputStream("prashantjaat.txt");
	//Reading source file and writing content to target file byte by byte
	
	int temp;
	
	while((temp = sourceStream.read())!= -1)
	targetStream.write((byte)temp);
	
	//Display the message for sucessfull execution of programm
	System.out.print("Program sucessfully executed");
  }
  
  finally{
     if(sourceStream!=null)
	 sourceStream.close();
	 
	 if(targetStream!=null)
	 targetStream.close();
  }
}}