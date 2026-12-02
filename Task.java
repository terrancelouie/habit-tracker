import java.util.*;
import javax.swing.*;
import java.io.Serializable;

public class Task implements Serializable
{
    String name;
    String description;
    int importance;
    Date date; 
    Date time;
    public static ArrayList<Task> tasks = new ArrayList<Task>();
    
    public Task(String name, String description, int importance, Date date, Date time){
        this.name = name;
        this.description = description;
        this.importance = importance;
        this.date = date;
        this.time = time;
    }
    public void addTask (){
        boolean added = false;
        for(int i = 0; i < Task.tasks.size(); i++){
            Task next = Task.tasks.get(i);
            if(this.getDate().before(next.getDate()) 
            || (this.getDate().equals(next.getDate()) && (this.getTime().after(next.getDate())))){
                Task.tasks.add(i, this);
                added = true;
                break;
            }
        }
        if (!added) Task.tasks.add(this);
    }
    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public int getImportance(){
        return importance;
    }
    public Date getDate(){
        return date;
    }
    public Date getTime(){
        return time;
    }
    public void setName(String n){
        name = n;
    }
    public void setDescription(String d){
        description = d;
    }
    public void setImportance(int i){
        importance = i;
    }
    public void setDate(Date d){
        date = d;
    }
    public void setTimee(Date t){
        time = t;
    }
}
