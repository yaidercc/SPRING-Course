package dev.yaidercc.ligapro.Model;

public class Team {
    private Long id;
    private String name;
    private String city;
    private Integer foundation;
    private Integer stadiumCapacity;

    public Team(Long id, String name, String city, Integer foundation, Integer stadiumCapacity) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.foundation = foundation;
        this.stadiumCapacity = stadiumCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getFoundation() {
        return foundation;
    }

    public void setFoundation(Integer foundation) {
        this.foundation = foundation;
    }

    public Integer getStadiumCapacity() {
        return stadiumCapacity;
    }

    public void setStadiumCapacity(Integer stadiumCapacity) {
        this.stadiumCapacity = stadiumCapacity;
    }
}
