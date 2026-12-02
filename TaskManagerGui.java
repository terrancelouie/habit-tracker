import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import org.jdatepicker.impl.*;
import java.time.LocalDate;
import java.text.SimpleDateFormat;
import javax.swing.event.*;

public class TaskManagerGui
{
    public static JPanel centerPanel;
    public static JPanel northPanel;
    public static JPanel southPanel;
    public static JPanel titlePanel;
    public static JPanel tasksPanel;
    public static JPanel createPanel;
    public static JInternalFrame createWindow;
    public static JInternalFrame descriptionWindow;
    
    static JLabel title;
    static JTextArea description;
    
    public static JLabel pointsDisplay;
    public static void makeTaskGui (){
        tasksPanel = new JPanel ();
        tasksPanel.setLayout(new BoxLayout(tasksPanel, BoxLayout.Y_AXIS));
            
        JLabel titleLabel = new JLabel("tasks");
        titleLabel.setFont(new Font("Times New Roman", Font.PLAIN, 60));
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new GridBagLayout());
        
        JPanel identifiers = new JPanel();
        identifiers.setLayout(new GridLayout(1,6));
        JLabel name = new JLabel("NAME");
        JLabel date = new JLabel("DATE");
        JLabel time = new JLabel("TIME");
        JLabel importance = new JLabel("IMPORTANCE");
        identifiers.add(new JLabel());
        identifiers.add(name);
        identifiers.add(date);
        identifiers.add(time);
        identifiers.add(importance);
        identifiers.add(new JLabel());
        
        JButton createTaskButton = new JButton(" +  create new task");
        createTaskButton.setFont(new Font("Georgia", Font.PLAIN, 16));
                
        JLabel pointsTitle = new JLabel(" POINTS:  ");
        pointsDisplay = new JLabel(Integer.toString(MainGui.points));
        pointsTitle.setFont(new Font("Courier New", Font.PLAIN, 16));
        pointsDisplay.setFont(new Font("Courier New", Font.PLAIN, 16));
        
        titlePanel.add(titleLabel);
        northPanel.add(titlePanel);
        northPanel.add(identifiers);
        centerPanel.add(tasksPanel);
        southPanel.add(createTaskButton);
        southPanel.add(pointsTitle);
        southPanel.add(pointsDisplay);
        
        createTaskButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                if(descriptionWindow.isVisible() == false){    
                    tasksPanel.setVisible(false);
                    createWindow.setVisible(true);
                }
            }
        });
    }
    public static void makeCreateWindow(){
        createWindow = new JInternalFrame("Create Task"); 
        
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        createWindow.add(p);
        
        createPanel = new JPanel();
        createPanel.add(createWindow);
        createPanel.setBorder(BorderFactory.createEmptyBorder(30,160,0,160));
        
        centerPanel.add(createPanel);

        //Task & Description Select
        JLabel taskName = new JLabel("Task Name");
        taskName.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextField nameField = new JTextField("", 1);
        JLabel description = new JLabel("Description");
        description.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextArea descriptionText = new JTextArea("", 1, 1);
        JScrollPane descriptionField = new JScrollPane(descriptionText);
        descriptionField.getViewport().setPreferredSize(new Dimension(500,100));
        
        //Date Select
        JPanel dateRow = new JPanel(); 
        UtilDateModel model = new UtilDateModel();
        Properties pr = new Properties();
        pr.put("text.today", "Today");
        pr.put("text.month", "Month");
        pr.put("text.year", "Year");
        JDatePanelImpl datePanel = new JDatePanelImpl(model, pr);
        JDatePickerImpl datePicker = new JDatePickerImpl(datePanel, new DateLabelFormatter());
        dateRow.add(new JLabel("Date: "));
        dateRow.add(datePicker);
        
        //Time Select
        JPanel timeRow = new JPanel();
        JTextField hours = new JTextField("00");
        JTextField minutes = new JTextField("00");;
        JSpinner timeSpinner = new JSpinner( new SpinnerDateModel() );
        JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(timeSpinner, "HH:mm");
        timeSpinner.setEditor(timeEditor);
        timeSpinner.setValue(new Date());
        timeRow.add(new JLabel("Time: "));
        timeRow.add(timeSpinner);
        
        //Importance Select
        JPanel importanceRow = new JPanel();
        String [] exc = {"!", "!!", "!!!"};
        JComboBox<String> select = new JComboBox<String>(exc);
        importanceRow.add(new JLabel("Importance: "));
        importanceRow.add(select);
        
        //Button Select
        JPanel buttonRow = new JPanel();
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JButton createButton = new JButton("Create");
        createButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        buttonRow.add(cancelButton);
        buttonRow.add(createButton);
        
        //Align
        taskName.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        dateRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        timeRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        importanceRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionField.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);
               
        p.add(taskName);
        p.add(nameField);
        p.add(dateRow);
        p.add(timeRow);
        p.add(importanceRow);
        p.add(description);
        p.add(descriptionField);
        p.add(buttonRow);
                
        createButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String selectedName = nameField.getText();
                Date selectedDate = (Date) datePicker.getModel().getValue();
                Date selectedTime = (Date) timeSpinner.getValue();
                int selectedImportance = select.getSelectedIndex();
                String selectedDescription = descriptionText.getText();

                if (!(selectedName == null || selectedDescription.equals("") || selectedDate == null)){
                    Task t = new Task (selectedName, selectedDescription, selectedImportance, selectedDate, selectedTime);
                    t.addTask();
                    updateTasksGui();
                }
                createWindow.setVisible(false);
                tasksPanel.setVisible(true);
            }
        });
        cancelButton.addActionListener(new ActionListener (){
            @Override
            public void actionPerformed(ActionEvent e){
                createWindow.setVisible(false);
                tasksPanel.setVisible(true);
            }
        });
        
        MainGui.window.repaint();
        MainGui.window.revalidate();
    }
    public static void makeDescWindow(){
        descriptionWindow = new JInternalFrame("Description");
                    
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        p.setLayout(new BorderLayout());
        
        descriptionWindow.setPreferredSize(new Dimension(400,400));
        
        descriptionWindow.add(p);
        
        JPanel descriptionPanel = new JPanel();
        descriptionPanel.setBorder(BorderFactory.createEmptyBorder(30,200,0,200)); 
        descriptionPanel.add(descriptionWindow);
        
        title = new JLabel();
        description = new JTextArea();
        description.setEditable(false);
        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        closeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        p.add(title, BorderLayout.NORTH);
        p.add(description, BorderLayout.CENTER);
        p.add(closeButton, BorderLayout.SOUTH);
        
        centerPanel.add(descriptionPanel);
        
        closeButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                descriptionWindow.setVisible(false);
                tasksPanel.setVisible(true);
            }
        });
        
        MainGui.window.repaint();
        MainGui.window.revalidate();
    }
    public static void updateTasksGui(){
        tasksPanel.removeAll();
        ArrayList<Task> tasks = Task.tasks;
        for(int i = 0; i < tasks.size(); i++){
            Task t = tasks.get(i);
            JPanel task = new JPanel();
            task.setLayout(new GridLayout(1,6));
            task.setPreferredSize(new Dimension(700, 50));
            
            JCheckBox check = new JCheckBox();
            
            JLabel n = new JLabel(t.getName());
            n.setFont(new Font("Gill Sans", Font.PLAIN, 20));
            
            SimpleDateFormat df = new SimpleDateFormat("MM/dd/yyyy");
            JLabel d = new JLabel(df.format(t.getDate()));
            d.setFont(new Font("Gill Sans", Font.PLAIN, 18));
            
            SimpleDateFormat tf = new SimpleDateFormat("HH:mm");
            JLabel ti = new JLabel(tf.format(t.getTime()));
            ti.setFont(new Font("Gill Sans", Font.PLAIN, 18));
            
            JLabel imp = new JLabel();
            if (t.getImportance() == 0) imp.setText("!");
            else if (t.getImportance() == 1) imp.setText("!!");
            else if (t.getImportance() == 2) imp.setText("!!!");
            imp.setFont(new Font("Gill Sans", Font.PLAIN, 24));
            imp.setForeground(new Color(255, 0, 0));
            
            JPanel descButtonPanel = new JPanel();
            descButtonPanel.setLayout(new GridBagLayout());
            JButton desc = new JButton("See Desc."); 
            descButtonPanel.add(desc);
            
            task.add(check);
            task.add(n);
            task.add(d);
            task.add(ti);
            task.add(imp);
            task.add(descButtonPanel);
            tasksPanel.add(task);
            
            check.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    tasksPanel.remove(task);
                    Task.tasks.remove(t);
                    MainGui.updatePoints(15 + (t.getImportance() * 5));
                    southPanel.revalidate();
                    southPanel.repaint();
                }
            });
            desc.addActionListener(new ActionListener (){
                @Override
                public void actionPerformed(ActionEvent e){
                    if(createWindow.isVisible() == false){
                        title.setText(t.getName());
                        description.setText(t.getDescription());
                        tasksPanel.setVisible(false);
                        descriptionWindow.setVisible(true);
                    }
                }
            });
            tasksPanel.revalidate();
            tasksPanel.repaint();
        }
    }
    public static void createTaskManagerGui(JPanel panel){
        centerPanel = new JPanel();
        northPanel = new JPanel();
        southPanel = new JPanel();
        
        northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        southPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        
        makeTaskGui();
        updateTasksGui();
        makeCreateWindow();
        makeDescWindow();
        
        panel.add(northPanel, BorderLayout.NORTH);
        panel.add(southPanel, BorderLayout.SOUTH);
        panel.add(centerPanel, BorderLayout.CENTER);
    }
}