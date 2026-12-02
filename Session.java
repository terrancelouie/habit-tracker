import java.util.*;
import java.io.Serializable;

public class Session implements Serializable
{
    String name;
    String description;
    Date date;
    public static ArrayList<Session> sessions = new ArrayList<Session>();
    
    public Session(String name, String description, Date date, int length){
        this.name = name;
        this.description = description;
        this.date = date;
    }
    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public Date getDate(){
        return date;
    }
    public void setName(String n){
        name = n;
    }
    public void setDescription(String d){
        description = d;
    }
    public void setDate(Date d){
        date = d;
    }
}
