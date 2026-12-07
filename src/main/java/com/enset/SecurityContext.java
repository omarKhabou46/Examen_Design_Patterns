package com.enset;

public class SecurityContext {
    private String user;
    private String password;
    private String[] roles;


    public SecurityContext(String user, String password, String[] roles) {
        this.user = user;
        this.password = password;
        this.roles = roles;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String[] getRoles() {
        return roles;
    }

    public void setRoles(String[] roles) {
        this.roles = roles;
    }

    public boolean hasRoleAgent() {
        for (String role : roles) {
            if (role.equals("AGENT")) return true;
        }
        return false;
    }
}
