package model;

import java.io.Serializable;

public class Coach extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String qualification;
    private String coachingRole;
    private String teamAssignment;

    public Coach(String id, String name, String gender, int age,
                 String qualification, String coachingRole, String teamAssignment) {
        super(id, name, gender, age);
        this.qualification = qualification;
        this.coachingRole = coachingRole;
        this.teamAssignment = teamAssignment;
    }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public String getCoachingRole() { return coachingRole; }
    public void setCoachingRole(String coachingRole) { this.coachingRole = coachingRole; }

    public String getTeamAssignment() { return teamAssignment; }
    public void setTeamAssignment(String teamAssignment) { this.teamAssignment = teamAssignment; }

    @Override
    public String getRole() { return "Coach"; }

    @Override
    public String toString() {
        return "Coach[" + getId() + " | " + getName() + " | " + coachingRole +
               " | Qualification: " + qualification + " | Team: " + teamAssignment + "]";
    }
}
