package model;

import java.io.Serializable;

public class LeagueCommissioner extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String commissionerCode;

    public LeagueCommissioner(String id, String name, String gender, int age, String commissionerCode) {
        super(id, name, gender, age);
        this.commissionerCode = commissionerCode;
    }

    public String getCommissionerCode() { return commissionerCode; }
    public void setCommissionerCode(String commissionerCode) { this.commissionerCode = commissionerCode; }

    @Override
    public String getRole() { return "League Commissioner"; }

    @Override
    public String toString() {
        return "LeagueCommissioner[" + getId() + " | " + getName() + " | Code: " + commissionerCode + "]";
    }
}
