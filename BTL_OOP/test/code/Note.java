/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;
import java.util.Date;
import java.sql.*;

public class Note {
    private String id, name;
    private Subject related_subject;
    private String content;
    private Date creationDate;
    // Note 
    public Note (String id, Subject related_subject, String name, String content, Date creationDate){
        this.id = id;
        setName(name);
        setRelated_subject(related_subject);
        setContent(content);
        this.creationDate = new Date();
    }
    // id
    public String getId(){
        return id;
    }
    // name
    public String getName(){
        return name;
    }
    public void setName(String name){
        if(!name.equals(""))
            this.name = name;
    }
    // related_subject
    public Subject getRelated_subject() {
        return related_subject;
    }
    public void setRelated_subject(Subject related_subject) {
        if (related_subject != null) {
            this.related_subject = related_subject;
        }
    }
    // content
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        if(!content.equals(""))
        this.content = content;
    }
    public void addContent(String newContent) {
        if(this.content.equals(""))
        this.content = newContent;
    } 
    public void removeContent() {
        this.content = "";
    }
    // creationDate
    public Date getCreationDate() {
        return creationDate;
    }
}