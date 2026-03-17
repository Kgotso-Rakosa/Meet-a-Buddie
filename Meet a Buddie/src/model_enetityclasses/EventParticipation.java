
package model_enetityclasses;

import java.time.LocalDateTime;

/**
 Represents a user joining an event
 * @author KGOTSO
 */
public class EventParticipation {
    
    //enum method
    public enum ParticipationStatus{
        JOINED,
        LEFT
    }
    
    //instance variables
    private int participationId;//using int for DB automatic incrementation
    private User user;
    private Event event;
    private ParticipationStatus participationStatus;
    private LocalDateTime dateJoined;
    
    //chained constructor/default construcor
    public EventParticipation(){//was passing null for the objs good?
        this(0,null,null,ParticipationStatus.LEFT,LocalDateTime.now());
    }
    
    //parameterised constructor
    public EventParticipation(int participationId,User user,Event event,ParticipationStatus participationStatus,LocalDateTime dateJoined){
        setParticipationId(participationId);
        setUser(user);
        setEvent(event);
        setParticipationStatus(participationStatus);
        setDateJoined(dateJoined);
    }
    
    //setter and getter 

    public int getParticipationId() {
        return participationId;
    }

    public void setParticipationId(int participationId) {
        this.participationId = participationId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User userId) {
        this.user = userId;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event eventId) {
        this.event = eventId;
    }

    
    public ParticipationStatus getParticipationStatus() {
        return participationStatus;
    }

    public void setParticipationStatus(ParticipationStatus participationStatus) {
        this.participationStatus = participationStatus;
    }

    public LocalDateTime getDateJoined() {
        return dateJoined;
    }

    public void setDateJoined(LocalDateTime dateJoined) {
        this.dateJoined = dateJoined;
    }

    @Override
    public String toString() {
        return "EventParticipation{" + "participationId=" + participationId + 
                ", user=" + user + 
                ", event=" + event + 
                ", participationStatus=" + participationStatus + 
                ", dateJoined=" + dateJoined + '}';
    }
    
}
