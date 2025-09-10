package com.israelnavarreterodriguez.kafkaproject.controller;

import com.israelnavarreterodriguez.kafkaproject.consumer.ChessAPIConsumer;
import com.israelnavarreterodriguez.kafkaproject.model.FunctionalException;
import com.israelnavarreterodriguez.kafkaproject.model.User;
import com.israelnavarreterodriguez.kafkaproject.model.UserStats;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URISyntaxException;

@RestController
@RequestMapping("v1")
public class ChessController {

    public ChessController(@Autowired ChessAPIConsumer chessAPIConsumer){
        this.chessAPIConsumer = chessAPIConsumer;
    }

    private final ChessAPIConsumer chessAPIConsumer;

    @Operation(
            summary = "Returns an User profile information on chess.com"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content(schema = @Schema(implementation = FunctionalException.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(schema = @Schema(implementation = Exception.class)))
    })
    @GetMapping(value = "/userProfile/{username}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)

    public User retrieveUserProfile(@PathVariable String username) throws URISyntaxException, FunctionalException {

        return chessAPIConsumer.retrieveUserProfile(username);
    }

    @Operation(
            summary = "Returns an User' stats information on chess.com"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User' stats found",
                    content = @Content(schema = @Schema(implementation = UserStats.class))),
            @ApiResponse(responseCode = "404", description = "User' stats not found", content = @Content(schema = @Schema(implementation = FunctionalException.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema(implementation = Exception.class)))
    })
    @GetMapping(value = "/userStats/{username}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public UserStats retrieveUserStats(@PathVariable String username) throws URISyntaxException, FunctionalException {

        return chessAPIConsumer.retrieveUserStats(username);
    }
}
