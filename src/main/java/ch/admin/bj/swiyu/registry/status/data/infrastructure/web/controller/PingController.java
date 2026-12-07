/*
 * SPDX-FileCopyrightText: 2026 Swiss Confederation
 *
 * SPDX-License-Identifier: MIT
 */

package ch.admin.bj.swiyu.registry.status.data.infrastructure.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Tag(name = "Ping Controller", description = "Verify the service is reachable")
public class PingController {

    @GetMapping("/ping")
    @Operation(summary = "IF-005.002 - Ping the service")
    @ApiResponse(responseCode = "200", description = "Service is reachable")
    public ResponseEntity<Void> ping() {
        return ResponseEntity.ok().build();
    }
}
