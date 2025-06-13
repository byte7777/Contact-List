package de.fhms.sweng.contactlist.inbound.externalApi;

public class JokeDTO {

    private String text;
    private String language;

    public JokeDTO() {}
    
    // Standard-Getter & Setter
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}

