package com.authentication.models;

public enum UserRole {
    MIT_SOFTWARE_ENGINEER("MIT Software Engineer"),
    DATA_SCIENCE_ENGINEER_99X("99X Data Science Engineer"),
    CREATIVE_SOFTWARE_AI_ENGINEER("Creative Software AI Engineer");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
