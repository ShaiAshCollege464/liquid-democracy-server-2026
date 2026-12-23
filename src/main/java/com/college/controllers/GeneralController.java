package com.college.controllers;

import com.college.responses.BasicResponse;
import com.college.utils.DbUtils;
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

    @RequestMapping(value = "/check-db", method = RequestMethod.GET)
    public BasicResponse checkDb() {
        try {
            if (dbUtils.isTeamSchemaActive()) {
                return new BasicResponse(true, null);
            }
        } catch (DataAccessException e) {
            return new BasicResponse(false, 1);
        }
        return new BasicResponse(false, 2);
    }
}
