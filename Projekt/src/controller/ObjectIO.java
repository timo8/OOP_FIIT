package controller;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import sales.Order;
 
public class ObjectIO {

	private static final String filepath="src/controller/order.ser";
	 
	/**
	 * Serializácia objektu
	 * @param serObj
	 */
    public void WriteObjectToFile(Object serObj) {	// serializacia
 
        try {
        	
            FileOutputStream fileOut = new FileOutputStream(filepath);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);
            objectOut.writeObject(serObj);
            objectOut.close();
            System.out.println("The Object  was succesfully written to a file");
 
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    /**
     * Deserializácia objektu
     */
   public void showObjectFromFile() {	// deserializacia
	   
	   Order o = null;
	   
	   try {
		   
	         FileInputStream fileIn = new FileInputStream(filepath);
	         ObjectInputStream in = new ObjectInputStream(fileIn);
	         o = (Order) in.readObject();
	         in.close();
	         fileIn.close();
	         
	      } catch (IOException i) {
	         i.printStackTrace();
	         System.out.println("Ziadna zakazka nebola vytvorena");
	         return;
	         
	      } catch (ClassNotFoundException c) {
	    	  
	         System.out.println("Order class not found");
	         c.printStackTrace();
	         
	         return;
	      }
	   	
	   System.out.println("Objednavka ID: " + o.getOrderID() + 
			   "\npocet mechanickych: " + o.getMechanicCount() + 
			   "\npocet smart: " + o.getSmartCount() + " \n");
   }
    
   public class ObjectDelete{
	   /**
	    * Vymazanie súboru s objednávkami pred ukonèením programu
	    */
	   public void deleteFile() {
		   
		   try {
			   
			   Path path = FileSystems.getDefault().getPath(filepath);
			   Files.delete(path);
			   
		   }  catch (NoSuchFileException x) {
	           System.err.format("%s: no such" + " file or directory%n", filepath);
	       } catch (IOException x) {
	           System.err.println(x);
	       }
		   
	   }
   }
    
}
