package model;

public abstract class Item {
    private int id;
    private String title;
    private boolean available;

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Item(int id, String title, boolean available) {
        this.id = id;
        this.title = title;
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("item id : %d\nitem title : %s\navailable : %b",id,title,available);
    }
}