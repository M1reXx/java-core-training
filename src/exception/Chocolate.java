package exception;

public enum Chocolate {
    MARS("MARS"),
    SNEAKERS("SNEAKERS"),
    BOUNTY("BOUNTY");

    public String value;

    Chocolate(String value) {
        this.value = value;
    }
}