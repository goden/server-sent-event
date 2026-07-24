package com.gordon.learning.serversentevent.controller;

import com.gordon.learning.serversentevent.persistence.entity.AgentAuditLog;
import com.gordon.learning.serversentevent.persistence.repository.AgentAuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@CrossOrigin(origins = "*")
public class AgentAuditLogController {

    @Autowired
    private AgentAuditLogRepository repository;

    @RequestMapping(method = RequestMethod.GET, name = "/logs")
    public ResponseEntity<List<AgentAuditLog>> getAllLogs() {
        List<AgentAuditLog> list = repository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
        return  new ResponseEntity<>(list, HttpStatus.OK);
    }

    @RequestMapping(method = RequestMethod.GET, name = "/logs/status/{status}")
    public ResponseEntity<List<AgentAuditLog>> getAllLogsByStatus(@PathVariable String status) {
        List<AgentAuditLog> list = repository.findByStatusOrderByCreatedAtDesc(status);
        return  new ResponseEntity<>(list, HttpStatus.OK);
    }

}
