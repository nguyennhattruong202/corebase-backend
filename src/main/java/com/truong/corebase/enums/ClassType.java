package com.truong.corebase.enums;

public enum ClassType {
    TRIAL, FIXED;

    public String getDisplayName() {
        return switch (this) {
            case TRIAL -> "Trial - Lớp trải nghiệm";
            case FIXED -> "Fixed - Lớp cố định";
        };
    }
}
