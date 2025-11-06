package com.ibm.hellobatch.model;



import jakarta.persistence.*;


@Table(name =  "coffee")
@Entity
public class Coffee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String roast;
    private String origin;

    public Coffee(Long id, String name, String roast, String origin) {
        this.id = id;
        this.name = name;
        this.roast = roast;
        this.origin = origin;
    }

    public Coffee() {
    }

    public Coffee(String name, String roast, String origin) {
        this(null, name, roast, origin);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getRoast() { return roast; }
    public String getOrigin() { return origin; }
}
