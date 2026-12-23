package com.college.responses;

public class SystemInfoResponse extends BasicResponse {
    private final String teamName;

    public SystemInfoResponse(String teamName) {
        super(true, null);
        this.teamName = teamName;
    }

    public String getTeamName() {
        return teamName;
    }
}
