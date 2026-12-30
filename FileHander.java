import java.io.*;
public class FileHander {
      private static final String FILE_NAME="movie-data.dat";
      public static Datafile loadData()
  {
            File file=new File(FILE_NAME);
            if(!file.exists()) return new Datafile();

            try{
              ObjectInputStream in=new ObjectInputStream(new 
                                                             FileInputStream(file));
                  return (Datafile) in.readObject();
            }
            catch(Exception e)
              {
                            System.out.println("Could Not Save data");

                            return new Datafile();
              }

  }
       public static void saveData(Datafile data)
  {
            try{
              ObjectOutputStream output=new ObjectOutputStream(new 
                                                                   FileOutputStream(FILE_NAME));
                    output.writeObject(data);
                     output.close(); 
            }
            catch(Exception e)
              {
                            System.out.println("Could Not Save data");          
              }
  }
}
