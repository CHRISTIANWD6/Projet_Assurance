package enumeration;

public enum AssuranceEnum {
    Habitat("ASSURANCE HABITATION"),
    Auto("ASSURANCE AUTOMOBILE");
    public final String label;
    AssuranceEnum (String label)
    {
        this.label=label;
    }

}
