package de.fhms.sweng.contactlist.inbound.externalApi;

public class JokeDTO {
    
    
        private int id;
        private String text	;
        private String created_at;
    
        // Getter & Setter
        public int getId(){ 
            return id; 
        }

        public void setId(int id){ 
            this.id = id; 
        }
    
        public String getText(){ 
        return text	; 
        }

        public void setText(String fact){ 
        this.text = fact; 
        }
    
        public String getCreated_at() { 
        return created_at; 
        }

        public void setCreated_at(String created_at){ 
        this.created_at = created_at; 
        }

}
