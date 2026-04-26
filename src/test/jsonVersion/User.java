package test.jsonVersion;

@JsonModelVersion(2)
public class User {
    public int version; // must be in JSON too
    public String name;
}
