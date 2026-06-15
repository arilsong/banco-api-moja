package com.bca.api.controller;

import com.bca.api.dto.*;
import com.bca.api.service.AppTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AppTransferController {

    private final AppTransferService transferService;

    @PostMapping
    public ResponseEntity<TransferInitiateResponse> initiateTransfer(@RequestBody TransferInitiateRequest request) {
        return ResponseEntity.ok(transferService.initiateTransfer(request));
    }

    @PutMapping("/{transferId}/confirm-party")
    public ResponseEntity<TransferConfirmPartyResponse> confirmParty(@PathVariable String transferId) {
        return ResponseEntity.ok(transferService.confirmParty(transferId));
    }

    @PutMapping("/{transferId}/confirm-quote")
    public ResponseEntity<TransferConfirmQuoteResponse> confirmQuote(@PathVariable String transferId) {
        return ResponseEntity.ok(transferService.confirmQuote(transferId));
    }
}
