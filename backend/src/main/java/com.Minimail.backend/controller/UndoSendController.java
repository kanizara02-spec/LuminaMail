package com.Minimail.backend.controller;

import com.Minimail.backend.service.UndoSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/undo")
@CrossOrigin(origins = "http://localhost:5173")
public class UndoSendController {

    @Autowired
    private UndoSendService undoSendService;

    @DeleteMapping("/{mailId}")
    public String undoMail(
            @PathVariable Long mailId
    ) {

        boolean success =
                undoSendService.undoSend(mailId);

        if(success){

            return "MAIL UNDO SUCCESS";

        }

        return "UNDO FAILED";

    }

}