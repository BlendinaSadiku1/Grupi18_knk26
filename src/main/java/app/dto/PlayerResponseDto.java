package app.dto;

public class PlayerResponseDto {
    private int id;
    private int teamId;
    private String teamName;
    private String firstName;
    private String lastName;
    private String position;
    private int shirtNumber;
    private String nationality;
    private int age;

    public PlayerResponseDto(int id, int teamId, String teamName, String firstName, String lastName,
                             String position, int shirtNumber, String nationality, int age) {
        this.id = id;
        this.teamId = teamId;
        this.teamName = teamName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.shirtNumber = shirtNumber;
        this.nationality = nationality;
        this.age = age;
    }

    public int getId() { return id; }
    public int getTeamId() { return teamId; }
    public String getTeamName() { return teamName; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
    public String getPosition() { return position; }
    public int getShirtNumber() { return shirtNumber; }
    public String getNationality() { return nationality; }
    public int getAge() { return age; }
}
