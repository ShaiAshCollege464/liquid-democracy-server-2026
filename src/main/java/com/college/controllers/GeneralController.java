package com.college.controllers;

import com.college.responses.BasicResponse;
import com.college.responses.SystemInfoResponse;
import com.college.responses.TeamMembersResponse;
import com.college.utils.DbUtils;
import com.college.utils.Definitions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class GeneralController {

    @Autowired
    private DbUtils dbUtils;

    @RequestMapping(value = "/get-system-info", method = RequestMethod.GET)
    public BasicResponse getSystemInfo() {
        try {
            if (dbUtils.isTeamSchemaActive()) {
                return new SystemInfoResponse(Definitions.TEAM_NAME);
            }
        } catch (DataAccessException e) {
            return new BasicResponse(false, 1);
        }
        return new BasicResponse(false, 2);
    }

    @RequestMapping(value = "/get-team-members", method = RequestMethod.GET)
    public TeamMembersResponse getTeamMembers() {
        return new TeamMembersResponse(Definitions.TEAM_MEMBERS);
    }
}
