package model_enetityclasses;

import java.time.LocalDateTime;

/**
 *Represents events
 * @author KGOTSO
 */
public class Event {

    //enum variable
    public enum EventStatus {
        UPCOMING,
        LIVE,
        ENDED
    }

    public enum Visibility{
        PRIVATE,
        PUBLIC
    }
    
    //instance variables
    private int eventId;//i used int so that i can use automatic incrementation in DB.
    private String eventName;
    private String description;
    private String location;
    private LocalDateTime eventDate;//I dont want to use LDT because it will provide the time the event was created.i want the user to set his own date.
    //if not mistaken should i use String. Ill then use LocalDate,Scanner,DateTimeFormatter,boolean to set the date.

    private Visibility visibility;//i used boolean because the event can be seen(public) or not seen(private).How will followers see the events?
    private EventStatus eventStatus; //i used enum variable
    private String createdBy;

    //default constructor/chained constructor
    public Event() {

        this(0, "set event name", "set description", "set location", LocalDateTime.now(), Visibility.PRIVATE, EventStatus.ENDED, "set creator");

    }

    //parameterised 
    public Event(int eventId, String eventName, String description, String location, LocalDateTime eventDate, Visibility visibility, EventStatus eventStatus, String createdBy) {

        setEventId(eventId);
        setEventName(eventName);
        setDescription(description);
        setLocation(location);
        setEventDate(eventDate);
        setVisibility(visibility);
        setEventStatus(eventStatus);
        setCreatedBy(createdBy);
    }

    //setters and getters
    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public Visibility isVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    public EventStatus getEventStatus() {
        return eventStatus;
    }

    public void setEventStatus(EventStatus eventStatus) {
        this.eventStatus = eventStatus;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {

        return "Event class{ eventId: " + eventId
                + " eventName: " + eventName
                + " description: " + description
                + " location: " + location
                + " eventDate: " + eventDate
                + " visibility: " + visibility
                + " eventStatus: " + eventStatus
                + " createdBy: " + createdBy;

    }
}
