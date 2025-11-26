package Trafficsystem.data.models;

public enum offence {
    OVER_SPEEDING( "over_speeding", 1000),
    DRINK_DRIVING("Bad_habit", 3000),
    NO_SEATBELT("fasten_your_seatbelt", 5000);

    private final String offenceName;
    private final int offenceAmount;

    public int getOffenceAmount() {
        return offenceAmount;
    }

    public String getOffenceName() {
        return offenceName;
    }



    offence(String offenceName, int offenceAmount ) {
        this.offenceName = offenceName;
        this.offenceAmount = offenceAmount;
    }







}