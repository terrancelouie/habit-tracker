import java.io.*;
import java.util.ArrayList;

public class DataSaver
{
    static File pointsFile;
    static File tasksFile;
    static File sessionsFile;
    static void initializeFiles() {
        try {
            String appSupportPath;
            

            // Check the operating system
            String osName = System.getProperty("os.name").toLowerCase();
            if (osName.contains("win")) {
                // For Windows, use the Documents folder
                appSupportPath = System.getProperty("user.home") + "\\Documents\\HabitTrackerData";
            } else if (osName.contains("mac")) {
                // For macOS, use the Application Support folder
                appSupportPath = System.getProperty("user.home") + "/Documents/HabitTrackerData";
            } else {
                // Default fallback (e.g., for Linux)
                appSupportPath = System.getProperty("user.home") + "/HabitTrackerData";
            }

    
            File folder = new File(appSupportPath);
            if (!folder.exists()) {
                folder.mkdirs();  // Create the folder if it doesn't exist
            }
    
            pointsFile = new File(folder, "points.txt");
            tasksFile = new File(folder, "tasks.txt");
            sessionsFile = new File(folder, "sessions.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void inputSave(){
        try{
            BufferedWriter inputPoints = new BufferedWriter(new FileWriter(pointsFile));
            inputPoints.write(String.valueOf(MainGui.points));
            inputPoints.close();

            FileOutputStream fosTasks = new FileOutputStream(tasksFile);
            ObjectOutputStream oosTasks = new ObjectOutputStream(fosTasks);
            oosTasks.writeObject(Task.tasks);
            oosTasks.close();

            FileOutputStream fosSessions = new FileOutputStream(sessionsFile);
            ObjectOutputStream oosSessions = new ObjectOutputStream(fosSessions);
            oosSessions.writeObject(Session.sessions);
            oosSessions.close();  
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public static void outputSave(){
        if (pointsFile != null){
            try{
                BufferedReader outputPoints = new BufferedReader(new FileReader(pointsFile));
                MainGui.points = Integer.parseInt(outputPoints.readLine());
                try
                {
                    FileInputStream fisTasks = new FileInputStream(tasksFile);
                    ObjectInputStream oisTasks = new ObjectInputStream(fisTasks);
                    Task.tasks = (ArrayList<Task>) oisTasks.readObject();
                    oisTasks.close();
                }
                catch (ClassNotFoundException cnfe)
                {
                    cnfe.printStackTrace();
                }
                
                try
                {
                    FileInputStream fisSessions = new FileInputStream(sessionsFile);
                    ObjectInputStream oisSessions = new ObjectInputStream(fisSessions);
                    Session.sessions = (ArrayList<Session>) oisSessions.readObject();
                    oisSessions.close();
                }
                catch (ClassNotFoundException cnfe)
                {
                    cnfe.printStackTrace();
                }
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}
