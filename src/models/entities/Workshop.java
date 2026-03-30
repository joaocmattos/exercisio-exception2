package models.entities;

import models.exceptions.WorkshopException;

public class Workshop {
    private String title;
    private int availableSeats;
    private int maxSeatsPerPearson;

    public Workshop() {
    }

    public Workshop(String title, int availableSeats, int maxSeatsPerPearson) {
        super();
        this.title = title;
        this.availableSeats = availableSeats;
        this.maxSeatsPerPearson = maxSeatsPerPearson;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public int getMaxSeatsPerPearson() {
        return maxSeatsPerPearson;
    }

    public void setMaxSeatsPerPearson(int maxSeatsPerPearson) {
        this.maxSeatsPerPearson = maxSeatsPerPearson;
    }

    public void register(int amount) {
        if (maxSeatsPerPearson < amount) {
            throw new WorkshopException("Registration error: The amount exceeds the maximum allowed per person");
        }
        else if (availableSeats < amount){
            throw new WorkshopException("Not enough available seats in the workshop");
        }
        this.availableSeats -= amount;
    }


}
