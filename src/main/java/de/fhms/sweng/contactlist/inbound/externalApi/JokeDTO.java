package de.fhms.sweng.contactlist.inbound.externalApi;

/**
 * Data Transfer Object (DTO) for representing a joke.
 * Contains the joke text and its language.
 */
public class JokeDTO {

    private String joke;
    private String language;

    public JokeDTO() {}

    /**
     * Gets the joke text.
     *
     * @return the joke text
     */
    public String getText() {
        return joke;
    }

    /**
     * Sets the joke text.
     *
     * @param text the joke text to set
     */
    public void setText(String text) {
        this.joke = text;
    }

    /**
     * Gets the language of the joke.
     *
     * @return the language
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Sets the language of the joke.
     *
     * @param language the language to set
     */
    public void setLanguage(String language) {
        this.language = language;
    }
}