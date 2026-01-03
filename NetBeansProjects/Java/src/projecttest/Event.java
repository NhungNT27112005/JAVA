/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Event {
    
}
/*

package code;
import java.util.Date;
public class Event {
    private String event_id;
    private String title;
    private Date time;
    private Schedule related_schedule;
    // Event
    public Event(String event_id, String title, Date time, Schedule related_schedule) {
        this.event_id = event_id;
        this.title = title;
        this.time = time;
        this.related_schedule = related_schedule;
    }
    // event_id
    public String getEventId(){
        return event_id;
    }
    public void setEventId (String event_id) {
        this.event_id = event_id;
    }
    // title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    // time
    public Date getTime() {
        return time;
    }
    // related_schedule
     public Schedule getRelated_schedule() {
        return related_schedule;
    }
    public void setRelated_schedule(Schedule related_schedule) {
        this.related_schedule = related_schedule;
    }
}

*/


/*
package code;
import java.util.Date;
public class Note {
    private String note_id;
    private Subject related_subject;
    private String title;
    private String content;
    private Date creationDate;
    // Note 
    public Note(String note_id, Subject related_subject, String title, String content, Date creationDate) {
        this.note_id = note_id;
        this.related_subject = related_subject;
        this.title = title;
        this.content = content;
        this.creationDate = creationDate;
    }
    // note_id
    public String getNoteId(){
        return note_id;
    }
    public void setNoteId (String node_id) {
        this.note_id = node_id;
    }
    // related_subject
    public Subject getRelated_subject() {
        return related_subject;
    }
    public void setRelated_subject(Subject related_subject) {
        this.related_subject = related_subject;
    }
     // title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    // content
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
     public void addContent(String newContent) {
        this.content = newContent;
    } 
     public void removeContent() {
    this.content = null;
    }
    // creationDate
    public Date getCreationDate() {
        return creationDate;
    }
    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
*/

/*
package code;
import java.util.List
import java.util.ArrayList;
public class Schedule {
    private String schedule_id;
    private Subject related_subject;
    private String name;
    private List<Event> events;
    public Schedule(String schedule_id, Subject related_subject, String name) {
        this.schedule_id = schedule_id;
        this.related_subject = related_subject;
        this.name = name;
        this.events = new ArrayList<>();
    }  
    public String getSchedule_id(){
        return schedule_id;
    }
     public Subject getRelated_subject() {
        return related_subject;
    } 
     public void setRelated_subject(Subject related_subject) {
        this.related_subject = related_subject;
    } 
    public String getName() {
        return name;
    }
     public void setName(String name) {
        this.name = name;
    }
     public void removeName() {
        this.name = null;
     }
    public List<Event> getEvents(){
        return events;
    }
    public void addEvent(Event event) {
        if (!this.events.contains(event)) {
            events.add(event);
        }
    }
     public void removeEvent(Event event) {
        if (this.events.contains(event))
            this.events.remove(event);
    }
}
*/