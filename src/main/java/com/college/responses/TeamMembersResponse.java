package com.college.responses;

import java.util.List;

public class TeamMembersResponse extends BasicResponse {
    private final List<String> teamMembers;

    public TeamMembersResponse(List<String> teamMembers) {
        super(true, null);
        this.teamMembers = teamMembers;
    }

    public List<String> getTeamMembers() {
        return teamMembers;
    }
}
