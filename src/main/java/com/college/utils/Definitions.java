package com.college.utils;

public class Definitions {

    // החליפו את הערך בשם הצוות במירכאות, למשל "team_orbit". עד אז הקוד לא יתקמפל.
    public static final String TEAM_NAME = ENTER_TEAM_NAME_HERE;

    public static void validateTeamName() {
        if (TEAM_NAME == null || !TEAM_NAME.matches("[a-z][a-z0-9_]{0,62}")
                || TEAM_NAME.equals("public") || TEAM_NAME.equals("information_schema")
                || TEAM_NAME.startsWith("pg_")) {
            throw new IllegalArgumentException(
                    "Invalid TEAM_NAME. Choose a unique lowercase team name, for example team_orbit.");
        }
    }
}
