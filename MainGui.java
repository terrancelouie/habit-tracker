 import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.event.*;
import java.io.*;

public class MainGui
{
    public static JFrame window;
    
    public static int points;
    public static JTabbedPane tabbedPane;
    public static void mainGui (){
        window = new JFrame("Habit Tracker");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tabbedPane = new JTabbedPane();
        window.add(tabbedPane);
        
        JPanel taskManagerPanel = new JPanel();
        JPanel studyTrackerPanel = new JPanel();
        JPanel shopPanel = new JPanel();
        taskManagerPanel.setLayout(new BorderLayout());
        studyTrackerPanel.setLayout(new BorderLayout());
        shopPanel.setLayout(new BorderLayout());

        tabbedPane.add("Task Manager", taskManagerPanel);
        tabbedPane.add("Study Tracker", studyTrackerPanel);
        tabbedPane.add("Shop", shopPanel);
        
        TaskManagerGui.createTaskManagerGui(taskManagerPanel);
        StudyTrackerGui.createStudyTrackerGui(studyTrackerPanel);
        ShopGui.createShopGui(shopPanel);
        
        window.setBounds(500, 500, 1080, 720);
        window.setResizable(true);
        window.setVisible(true);
        
        window.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                DataSaver.inputSave();
            }
            
        });
    }
    public static void updatePoints(int p){
        points += p;
        TaskManagerGui.pointsDisplay.setText(Integer.toString(points));
        StudyTrackerGui.pointsDisplay.setText(Integer.toString(points));
        ShopGui.pointsDisplay.setText(Integer.toString(points));
    }
    public static void main(String[] args){
        DataSaver.initializeFiles();
        DataSaver.outputSave();
        mainGui();
    }
}