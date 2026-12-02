import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class StudyTrackerGui
{
    public static JPanel centerPanel;
    public static JPanel northPanel;
    public static JPanel southPanel;
    public static JInternalFrame saveWindow;
    public static JInternalFrame historyWindow;
    public static JPanel stopwatchPanel;
    public static JPanel hPanel;
    
    public static int elapsedTime = 0;
    public static Timer timer;
    
    public static JLabel pointsDisplay;
    public static void makeStopWatch(){
        stopwatchPanel = new JPanel();
        stopwatchPanel.setLayout(new GridBagLayout());
        stopwatchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("study session", JLabel.CENTER);
        titleLabel.setFont(new Font("Times New Roman", Font.PLAIN, 60));
        
        JLabel timeLabel = new JLabel("00:00:00");
        timeLabel.setFont(new Font("Times New Roman", Font.PLAIN, 100));
        
        JButton startButton = new JButton("start");
        startButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        JButton pauseButton = new JButton("pause");
        pauseButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        JButton resetButton = new JButton("reset");
        resetButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        JButton saveButton = new JButton("save");
        saveButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        JButton historyButton = new JButton("reflections");
        historyButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        
        JLabel pointsTitle = new JLabel(" POINTS:  ");
        pointsDisplay = new JLabel(Integer.toString(MainGui.points));
        pointsTitle.setFont(new Font("Courier New", Font.PLAIN, 16));
        pointsDisplay.setFont(new Font("Courier New", Font.PLAIN, 16));
        
        northPanel.add(titleLabel);
        stopwatchPanel.add(timeLabel);
        southPanel.add(startButton);
        southPanel.add(pauseButton);
        southPanel.add(resetButton);
        southPanel.add(saveButton);
        southPanel.add(historyButton);
        southPanel.add(pointsTitle);
        southPanel.add(pointsDisplay);
        centerPanel.add(stopwatchPanel);
        
        timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                elapsedTime += 1000;
                int hours = elapsedTime / 3600000;
                int minutes = (elapsedTime % 3600000) / 60000;
                int seconds = (elapsedTime % 60000) / 1000;
                String time = String.format("%02d:%02d:%02d", hours, minutes, seconds);
                timeLabel.setText(time);
            }
        });
        startButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                timer.start();
            }
        });
        pauseButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                timer.stop();
            }
        });
        resetButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                timer.stop();
                elapsedTime = 0;
                
                int hours = elapsedTime / 3600000;
                int minutes = (elapsedTime % 3600000) / 60000;
                int seconds = (elapsedTime % 60000) / 1000;
                String time = String.format("%02d:%02d:%02d", hours, minutes, seconds);
                timeLabel.setText(time);
            }
        });
        saveButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                if (historyWindow.isVisible() == false){
                    timer.stop();
                    stopwatchPanel.setVisible(false);
                    saveWindow.setVisible(true);
                }
            }
        });
        historyButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                if(saveWindow.isVisible() == false){
                    stopwatchPanel.setVisible(false);
                    historyWindow.setVisible(true);
                }
            }
        });
    }
    public static void makeSaveWindow(){
        saveWindow = new JInternalFrame("Save Session");
        
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        
        saveWindow.add(p);
        
        JPanel savePanel = new JPanel();
        savePanel.add(saveWindow);
        savePanel.setBorder(BorderFactory.createEmptyBorder(30,200,0,200)); 
        
        centerPanel.add(savePanel);
        
        //Name & Description Select
        JLabel sessionName = new JLabel("Session Name");
        sessionName.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextField nameField = new JTextField("", 1);
        JLabel description = new JLabel("Description");
        description.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextArea descriptionText = new JTextArea("", 1, 1);
        JScrollPane descriptionField = new JScrollPane(descriptionText);
        descriptionField.getViewport().setPreferredSize(new Dimension(500,100));
        
        //Button Select
        JPanel buttonPanel = new JPanel();
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JButton saveButton = new JButton("Save");
        saveButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        //Align
        sessionName.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionField.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        p.add(sessionName);
        p.add(nameField);
        p.add(description);
        p.add(descriptionField);
        p.add(buttonPanel);
        
        saveButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int pointsGained = (int)(((elapsedTime/60000)/30)*15);
                MainGui.updatePoints(pointsGained);
                
                String selectedName = nameField.getText();
                String selectedDescription = descriptionText.getText();
                if (!(selectedName == null || selectedDescription.equals(""))){
                    Date date = new Date();
                    Session s = new Session(selectedName, selectedDescription, date, 0);
                    Session.sessions.add(s);
                    updateHistoryGui();
                }
                elapsedTime = 0;
                saveWindow.setVisible(false);
                stopwatchPanel.setVisible(true);
            }
        });
        cancelButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                saveWindow.setVisible(false);
                stopwatchPanel.setVisible(true);
            }
        });
                
        MainGui.window.repaint();
        MainGui.window.revalidate();
    }
    public static void makeHistoryWindow(){
        historyWindow = new JInternalFrame("Reflections");
        
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        p.setLayout(new BorderLayout());
        
        historyWindow.add(p);
        
        JPanel identifiers = new JPanel();
        identifiers.setLayout(new GridLayout(1,3));
        JLabel name = new JLabel("NAME");
        JLabel date = new JLabel("DATE");
        JLabel duration = new JLabel("DURATION");
        identifiers.add(name);
        identifiers.add(date);
        identifiers.add(duration);
        
        JPanel historyPanel = new JPanel();
        historyPanel.setBorder(BorderFactory.createEmptyBorder(30,200,0,200)); 
        historyPanel.add(historyWindow);
        
        centerPanel.add(historyPanel);
        
        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        closeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        hPanel = new JPanel();
        hPanel.setLayout(new BoxLayout(hPanel, BoxLayout.Y_AXIS));
        
        JScrollPane reflectionList = new JScrollPane(hPanel);
        reflectionList.setPreferredSize(new Dimension(500, 250));
        
        updateHistoryGui();
        
        p.add(identifiers, BorderLayout.NORTH);
        p.add(reflectionList, BorderLayout.CENTER);
        p.add(closeButton, BorderLayout.SOUTH);
    
        closeButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                historyWindow.setVisible(false);
                stopwatchPanel.setVisible(true);
                updateHistoryGui();
            }
        });
                
        MainGui.window.repaint();
        MainGui.window.revalidate();
    }
    public static void updateHistoryGui(){
        hPanel.removeAll();
        for (int i = 0; i < Session.sessions.size(); i++){
            Session s = Session.sessions.get(i);
            JPanel reflection = new JPanel();
            reflection.setLayout(new BoxLayout(reflection, BoxLayout.Y_AXIS));
            reflection.setBorder(BorderFactory.createLineBorder(Color.black));
            JPanel details = new JPanel();
            details.setLayout(new GridLayout(1,3));
            details.add(new JLabel(s.getName()));
            
            SimpleDateFormat df = new SimpleDateFormat("MM/dd/yyyy");
            details.add(new JLabel(df.format(s.getDate())));
            
            int hours = elapsedTime / 3600000;
            int minutes = (elapsedTime % 3600000) / 60000;
            int seconds = (elapsedTime % 60000) / 1000;
            String time = String.format("%02d:%02d:%02d", hours, minutes, seconds);
            
            details.add(new JLabel(time));
            reflection.add(details);
            JTextArea description = new JTextArea(s.getDescription());
            description.setEditable(false);
            reflection.add(description);
            hPanel.add(reflection);
        }
    }
    public static void createStudyTrackerGui(JPanel panel){
        centerPanel = new JPanel();
        northPanel = new JPanel();
        southPanel = new JPanel();
        
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        southPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        
        makeStopWatch();
        makeSaveWindow();
        makeHistoryWindow();
        
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(northPanel, BorderLayout.NORTH);
        panel.add(southPanel, BorderLayout.SOUTH);
    }
}
