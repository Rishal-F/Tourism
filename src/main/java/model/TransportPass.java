package model;

import java.time.LocalDate;

public class TransportPass {
    private int passId;
    private int userId;
    private String type;
    private LocalDate validity;

    public TransportPass() {}

    public TransportPass(int passId, int userId, String type, LocalDate validity) {
        this.passId = passId;
        this.userId = userId;
        this.type = type;
        this.validity = validity;
    }

    public int getPassId() { return passId; }
    public void setPassId(int passId) { this.passId = passId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDate getValidity() { return validity; }
    public void setValidity(LocalDate validity) { this.validity = validity; }
}
