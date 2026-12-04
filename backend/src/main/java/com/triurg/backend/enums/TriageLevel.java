package com.triurg.backend.enums;

public enum TriageLevel {
    LEVEL_1,
    LEVEL_2,
    LEVEL_3,
    LEVEL_4,
    LEVEL_5;

    public int getMaxWaitingMinutes() {
        return switch (this) {
            case LEVEL_1 -> 0;
            case LEVEL_2 -> 30;
            case LEVEL_3 -> 120;
            case LEVEL_4 -> 180;
            case LEVEL_5 -> 240;
        };
    }
}
