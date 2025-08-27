import  MarvellousPackerUnpacker.MarvellousPacker;

import java.io.*;
import java.util.*;

class program468
{
    public static void main(String[] args) 
    {
        try 
        {
            Scanner sobj = new Scanner(System.in);
            
            System.out.println("Enter the directory name of directory that you want to pack : ");
            String DirName = sobj.nextLine();

            System.out.println("Enter the directory name of file that you want to create for packing : ");
            String PackName = sobj.nextLine();

            MarvellousPacker mobj = new MarvellousPacker(PackName,DirName);

            mobj.PackingActivity();
        }     
        catch (Exception e) 
        {}     
    }//End of main
}//End of program467 class
