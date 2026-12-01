
package fr.cernoverdict.senatus.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "motion_events")
public class MotionEvent {

    @Id
    private String id;

    private String image;

    protected MotionEvent() {
    }

    public MotionEvent(String id, String image) {
        this.id = id;
        this.image = image;
    }

    public String getId() {
        return id;
    }

    public String getImage() {
        return image;
    }
}
