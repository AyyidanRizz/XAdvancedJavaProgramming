package Meet9;

import java.util.*;
public class homework11_1_object {
    private String color="white";
    private boolean filled=false;
    private Date dateCreated;

    public homework11_1_object(){
        dateCreated=new Date();
    }

    public  homework11_1_object(String color, boolean filled){
        dateCreated=new Date();
        this.color=color;
        this.filled=filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "created on " + dateCreated +
               "\ncolor: " + color +
               " and filled: " + filled;
    }
}
