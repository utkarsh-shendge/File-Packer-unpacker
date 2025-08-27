import MarvellousPackerUnpacker.MarvellousUnpacker.java;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

class program478
{
    public static void main(String[] args) 
    {
        try 
        {
            Scanner sobj = new Scanner(System.in);
            
            System.out.println("Enter the directory name of file which contains packed data : ");
            String PackName = sobj.nextLine();

            MarvellousUnpacker mobj = new MarvellousUnpacker(PackName);

            mobj.UnpackingActivity();
        }     
        catch (Exception e) 
        {}     
    }//End of main
}//End of program469 class
