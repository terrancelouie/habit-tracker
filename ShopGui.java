import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import javax.swing.event.*;

public class ShopGui
{
    public static JPanel wishShop;
    public static JPanel northPanel;
    public static JPanel southPanel;
    public static JPanel centerPanel;
    public static JInternalFrame addWindow;
    
    public static JLabel pointsDisplay;
    public static void makeShop(){
        wishShop = new JPanel();
        wishShop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel wishlistTitle = new JLabel("wishlist");
        wishlistTitle.setFont(new Font("Times New Roman", Font.PLAIN, 60));
        
        JButton itemButton = new JButton(" + add item");
        itemButton.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        
        JLabel pointsTitle = new JLabel(" POINTS:  ");
        pointsDisplay = new JLabel(Integer.toString(MainGui.points));
        pointsTitle.setFont(new Font("Courier New", Font.PLAIN, 16));
        pointsDisplay.setFont(new Font("Courier New", Font.PLAIN, 16));
        
        itemButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                wishShop.setVisible(false);
                addWindow.setVisible(true);
            }
        });
        
        northPanel.add(wishlistTitle);
        centerPanel.add(wishShop);
        southPanel.add(itemButton);
        southPanel.add(pointsTitle);
        southPanel.add(pointsDisplay);
    }
    public static void makeAddWindow(){
        addWindow = new JInternalFrame("Add Item");
        
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        
        addWindow.add(p);
        
        JPanel addPanel = new JPanel();
        addPanel.add(addWindow);
        addPanel.setBorder(BorderFactory.createEmptyBorder(30,200,0,200)); 
        
        centerPanel.add(addPanel);
        
        //Name & Description Select
        JLabel itemName = new JLabel("Item Name");
        itemName.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextField itemField = new JTextField("", 1);
        itemField.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JLabel itemCost = new JLabel("Item Cost");
        itemCost.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JTextField costField = new JTextField("", 1);
        costField.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        
        //Button Select
        JPanel buttonPanel = new JPanel();
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        JButton addButton = new JButton("Add");
        addButton.setFont(new Font("Gill Sans",Font.PLAIN, 16));
        buttonPanel.add(cancelButton);
        buttonPanel.add(addButton);
        
        //Align
        itemName.setAlignmentX(Component.LEFT_ALIGNMENT);
        itemField.setAlignmentX(Component.LEFT_ALIGNMENT);
        itemCost.setAlignmentX(Component.LEFT_ALIGNMENT);
        costField.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        p.add(itemName);
        p.add(itemField);
        p.add(itemCost);
        p.add(costField);
        p.add(buttonPanel);
        
        addButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String selectedItem = itemField.getText();
                int selectedPrice = Integer.parseInt(costField.getText());
                if (!(selectedItem == null || selectedPrice == 0)){
                    JPanel itemPanel = new JPanel();
                    itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));
                    itemPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                    // itemPanel.setBorder(BorderFactory.createLineBorder(Color.black));
                    // itemPanel.setPreferredSize(new Dimension(150, 100));
                    JLabel name = new JLabel(selectedItem);
                    JLabel price = new JLabel(String.valueOf(selectedPrice) + " points");
                    JButton buyButton = new JButton("buy");
                    
                    name.setFont(new Font("Times New Roman",Font.PLAIN, 24));
                    price.setFont(new Font("Times New Roman",Font.PLAIN, 16));
                    buyButton.setFont(new Font("Times New Roman",Font.PLAIN, 16));
                    
                    name.setAlignmentX(Component.CENTER_ALIGNMENT);
                    price.setAlignmentX(Component.CENTER_ALIGNMENT);
                    buyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
                    name.setAlignmentY(Component.CENTER_ALIGNMENT);
                    price.setAlignmentY(Component.CENTER_ALIGNMENT);
                    buyButton.setAlignmentY(Component.CENTER_ALIGNMENT);
                    
                    buyButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            if(MainGui.points >= selectedPrice){
                                wishShop.remove(itemPanel);
                                MainGui.updatePoints(selectedPrice*-1); 
                                wishShop.revalidate();
                                wishShop.repaint();
                            }
                        }
                    });
                    
                    itemPanel.add(name);
                    itemPanel.add(price);
                    itemPanel.add(buyButton);
                    wishShop.add(itemPanel);
                }
                addWindow.setVisible(false);
                wishShop.setVisible(true);
            }
        });
        cancelButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                addWindow.setVisible(false);
                wishShop.setVisible(true);
            }
        });
                
        MainGui.window.repaint();
        MainGui.window.revalidate();
    }
    public static void createShopGui(JPanel panel){
        JTabbedPane shopTabs = new JTabbedPane();
        
        JPanel wishlistPanel = new JPanel();
        wishlistPanel.setLayout(new BorderLayout());
        
        shopTabs.add("Wishlist Unlock", wishlistPanel);
        
        northPanel = new JPanel();
        southPanel = new JPanel();
        centerPanel = new JPanel();
        
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        southPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        
        makeShop();
        makeAddWindow();
        
        panel.add(shopTabs);
        
        wishlistPanel.add(northPanel, BorderLayout.NORTH);
        wishlistPanel.add(centerPanel, BorderLayout.CENTER);
        wishlistPanel.add(southPanel, BorderLayout.SOUTH);
    }
}
