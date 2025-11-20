package mx.edu.utez.gmuback.modules.rol;

public enum Role {
    ADMIN("ROLE_ADMIN"),
    STUDENT("ROLE_STUDENT");

    private final String name;

    Role(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
