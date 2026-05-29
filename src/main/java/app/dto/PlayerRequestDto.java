package app.dto;

public class PlayerRequestDto {
    private int teamId;
    private String firstName;
    private String lastName;
    private String position;
    private int shirtNumber;
    private String nationality;
    private int age;

    public PlayerRequestDto(int teamId, String firstName, String lastName, String position, int shirtNumber, String nationality, int age) {
        this.teamId = teamId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.shirtNumber = shirtNumber;
        this.nationality = nationality;
        this.age = age;
    }

    public int getTeamId() { return teamId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPosition() { return position; }
    public int getShirtNumber() { return shirtNumber; }
    public String getNationality() { return nationality; }
    public int getAge() { return age; }
}
