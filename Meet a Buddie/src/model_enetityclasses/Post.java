
package model_enetityclasses;

import java.time.LocalDateTime;

/**
 * Represents content posted inside an event
 * @author KGOTSO
 */
public class Post {
    
    //instance variables
    private int postId;
    private User user;//use obj to get userId
    private Event event; //use obj to get eventId
    private String caption;
    private LocalDateTime datePosted;
    
    //chained constructor 
    public Post(){
        this(0,null,null,"set caption",LocalDateTime.now());
    }
    
    //parameterised constructor
    public Post(int postId,User user,Event event,String caption,LocalDateTime datePosted){
        setPostId(postId);
        setUser(user);
        setEvent(event);
        setCaption(caption);
        setDatePosted(datePosted);
    }
    
    //setter and getter

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public LocalDateTime getDatePosted() {
        return datePosted;
    }

    public void setDatePosted(LocalDateTime datePosted) {
        this.datePosted = datePosted;
    }

    @Override
    public String toString() {
        return "Post{" + "postId=" + 
                postId + ", user=" + 
                user + ", event=" + 
                event + ", caption=" +
                caption + ", datePosted=" +
                datePosted + '}';
    }
    
    
}
