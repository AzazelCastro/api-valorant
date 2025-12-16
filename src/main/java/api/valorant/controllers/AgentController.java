package api.valorant.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.valorant.exceptions.ErrorResponse;
import api.valorant.models.AgentDataModel;
import api.valorant.models.AllAgentsDataModel;
import api.valorant.services.AgentService;

import java.util.UUID;

@Tag(name = "Agent Controller", description = "Request controller for agents")
@RestController
@RequestMapping("/api/valorant/agents")
@RequiredArgsConstructor
public class AgentController {
    private final AgentService agentService;

    @Operation(
        summary = "Retrieve all agents",
        description = "Fetches all agents available in the Valorant API.",
        tags = {"Agent Controller"}
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Agents retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AllAgentsDataModel.class),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                 "agents": [
                                     {
                                         "id": "e370fa57-4757-3604-3648-499e1f642d3f",
                                         "name": "Gekko",
                                         "skills": [
                                             {
                                                 "name": "Wingman",
                                                 "description": "EQUIP Wingman. FIRE to send Wingman forward seeking enemies. Wingman unleashes a concussive blast toward the first enemy he sees. ALT FIRE when targeting a Spike site or planted Spike to have Wingman defuse or plant the Spike. To plant, Gekko must have the Spike in his inventory. When Wingman expires he reverts into a dormant globule. INTERACT to reclaim the globule and gain another Wingman charge after a short cooldown.",
                                                 "slot": "Ability1"
                                             },
                                             {
                                                 "name": "Dizzy",
                                                 "description": "EQUIP Dizzy. FIRE to send Dizzy soaring forward through the air. Dizzy charges then unleashes plasma blasts at enemies in line of sight. Enemies hit by her plasma are Blinded. When Dizzy expires she reverts into a dormant globule. INTERACT to reclaim the globule and gain another Dizzy charge after a short cooldown.",
                                                 "slot": "Ability2"
                                             },
                                             {
                                                 "name": "Mosh Pit",
                                                 "description": "EQUIP Mosh. FIRE to throw Mosh like a grenade. ALT FIRE to lob. Upon landing Mosh duplicates across a large area that deals a small amount of damage over time then after a short delay explodes.",
                                                 "slot": "Grenade"
                                             },
                                             {
                                                 "name": "Thrash",
                                                 "description": "EQUIP Thrash. FIRE to link with Thrash’s mind and steer her through enemy territory. ACTIVATE to lunge forward and explode, Detaining any players in a small radius. When Thrash expires she reverts into a dormant globule. INTERACT to reclaim the globule and gain another Thrash charge after a short cooldown. Thrash can be reclaimed once.",
                                                 "slot": "Ultimate"
                                             }
                                         ]
                                     },
                                     {
                                         "id": "dade69b4-4f5a-8528-247b-219e5a1facd6",
                                         "name": "Fade",
                                         "skills": [
                                             {
                                                 "name": "Seize",
                                                 "description": "EQUIP a knot of raw fear. FIRE to throw. The knot drops down after a set time. RE-USE to drop the knot early. The knot ruptures on impact, holding nearby enemies in place. Held enemies are Deafened, and Decayed.",
                                                 "slot": "Ability1"
                                             },
                                             {
                                                 "name": "Haunt",
                                                 "description": "EQUIP a haunting watcher. FIRE to throw. The watcher drops down after a set time. RE-USE to drop the watcher early. The watcher lashes out on impact, Revealing enemies in its line of sight and creating terror trails to them. Enemies can destroy the watcher.",
                                                 "slot": "Ability2"
                                             },
                                             {
                                                 "name": "Prowler",
                                                 "description": "EQUIP a prowler. FIRE to send the prowler forward. HOLD FIRE to steer the prowler towards your crosshair. The prowler will chase down the first enemy or terror trail it sees, and Nearsight the enemy on impact.",
                                                 "slot": "Grenade"
                                             },
                                             {
                                                 "name": "Nightfall",
                                                 "description": "EQUIP the power of nightmare itself. FIRE to unleash a wave of unstoppable nightmare energy. Enemies caught in the wave are Marked by terror trails, Deafened, and Decayed.",
                                                 "slot": "Ultimate"
                                             }
                                         ]
                                     }
                                ]
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Bad Request",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = {
                    @ExampleObject(
                        value = """
                        {
                            "path": "/api/valorant/agents",
                            "method": "GET",
                            "status": 400,
                            "statusText": "Bad Request",
                            "message": "Invalid request"
                        }
                    """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Unauthorized",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "GET",
                                "status": 401,
                                "statusText": "Unauthorized",
                                "message": "Authentication required"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Forbidden",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "GET",
                                "status": 403,
                                "statusText": "Forbidden",
                                "message": "Access denied"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Not Found",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = {
                    @ExampleObject(
                        value =
                            """
                                {
                                    "path": "/api/valorant/agents",
                                    "method": "GET",
                                    "status": 404,
                                    "statusText": "Not Found",
                                    "message": "Agent not found"
                                }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "405",
            description = "Method Not Allowed",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "POST",
                                "status": 405,
                                "statusText": "Method Not Allowed",
                                "message": "POST method not allowed for this endpoint"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "406",
            description = "Not Acceptable",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "GET",
                                "status": 406,
                                "statusText": "Not Acceptable",
                                "message": "Requested content type not acceptable"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Conflict",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "POST",
                                "status": 409,
                                "statusText": "Conflict",
                                "message": "Conflict occurred creating resource"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "410",
            description = "Gone",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "GET",
                                "status": 410,
                                "statusText": "Gone",
                                "message": "Resource no longer available"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "415",
            description = "Unsupported Media Type",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "POST",
                                "status": 415,
                                "statusText": "Unsupported Media Type",
                                "message": "Content type not supported"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "422",
            description = "Unprocessable Content",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "POST",
                                "status": 422,
                                "statusText": "Unprocessable Content",
                                "message": "Cannot process request content"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "429",
            description = "Too Many Requests",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents",
                                "method": "GET",
                                "status": 429,
                                "statusText": "Too Many Requests",
                                "message": "Rate limit exceeded"
                            }
                        """
                )
            )
        )
    })
    @GetMapping
    public ResponseEntity<AllAgentsDataModel> getAllAgents() {
        return ResponseEntity.ok(agentService.getAllAgents());
    }

    @Operation(
        summary = "Retrieve agent by ID",
        description = "Fetches a specific agent by their UUID.",
        tags = {"Agent Controller"},
        parameters = {
            @Parameter(
                name = "id",
                description = "Agent identifier code",
                required = true,
                example = "e370fa57-4757-3604-3648-499e1f642d3f"
            )
        }
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Agent retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AgentDataModel.class),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "agent": {
                                    "id": "e370fa57-4757-3604-3648-499e1f642d3f",
                                    "name": "Gekko",
                                    "skills": [
                                        {
                                            "name": "Wingman",
                                            "description": "EQUIP Wingman. FIRE to send Wingman forward seeking enemies. Wingman unleashes a concussive blast toward the first enemy he sees. ALT FIRE when targeting a Spike site or planted Spike to have Wingman defuse or plant the Spike. To plant, Gekko must have the Spike in his inventory. When Wingman expires he reverts into a dormant globule. INTERACT to reclaim the globule and gain another Wingman charge after a short cooldown.",
                                            "slot": "Ability1"
                                        },
                                        {
                                            "name": "Dizzy",
                                            "description": "EQUIP Dizzy. FIRE to send Dizzy soaring forward through the air. Dizzy charges then unleashes plasma blasts at enemies in line of sight. Enemies hit by her plasma are Blinded. When Dizzy expires she reverts into a dormant globule. INTERACT to reclaim the globule and gain another Dizzy charge after a short cooldown.",
                                            "slot": "Ability2"
                                        },
                                        {
                                            "name": "Mosh Pit",
                                            "description": "EQUIP Mosh. FIRE to throw Mosh like a grenade. ALT FIRE to lob. Upon landing Mosh duplicates across a large area that deals a small amount of damage over time then after a short delay explodes.",
                                            "slot": "Grenade"
                                        },
                                        {
                                            "name": "Thrash",
                                            "description": "EQUIP Thrash. FIRE to link with Thrash’s mind and steer her through enemy territory. ACTIVATE to lunge forward and explode, Detaining any players in a small radius. When Thrash expires she reverts into a dormant globule. INTERACT to reclaim the globule and gain another Thrash charge after a short cooldown. Thrash can be reclaimed once.",
                                            "slot": "Ultimate"
                                        }
                                    ]
                                }
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Bad Requests",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = {
                    @ExampleObject(
                        name = "Method Argument Type Mismatch",
                        summary = "Invalid UUID format",
                        value = """
                        {
                            "path": "/api/valorant/agents/id/abc",
                            "method": "GET",
                            "status": 400,
                            "statusText": "Bad Request",
                            "message": "O valor informado para: 'id' é inválido"
                        }
                    """
                    ),
                    @ExampleObject(
                        name = "HttpClientErrorException.BadRequest",
                        summary = "Invalid request content",
                        value = """
                        {
                            "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                            "method": "GET",
                            "status": 400,
                            "statusText": "Bad Request",
                            "message": "Invalid request"
                        }
                    """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Unauthorized",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "GET",
                                "status": 401,
                                "statusText": "Unauthorized",
                                "message": "Authentication required"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Forbidden",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "GET",
                                "status": 403,
                                "statusText": "Forbidden",
                                "message": "Access denied"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Not Found",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = {
                    @ExampleObject(
                        value =
                            """
                                {
                                    "path": "/api/valorant/agents/id/00000000-0000-0000-0000-000000000000",
                                    "method": "GET",
                                    "status": 404,
                                    "statusText": "Not Found",
                                    "message": "Agent not found"
                                }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "405",
            description = "Method Not Allowed",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "POST",
                                "status": 405,
                                "statusText": "Method Not Allowed",
                                "message": "POST method not allowed for this endpoint"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "406",
            description = "Not Acceptable",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "GET",
                                "status": 406,
                                "statusText": "Not Acceptable",
                                "message": "Requested content type not acceptable"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Conflict",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "POST",
                                "status": 409,
                                "statusText": "Conflict",
                                "message": "Conflict occurred creating resource"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "410",
            description = "Gone",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "GET",
                                "status": 410,
                                "statusText": "Gone",
                                "message": "Resource no longer available"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "415",
            description = "Unsupported Media Type",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "POST",
                                "status": 415,
                                "statusText": "Unsupported Media Type",
                                "message": "Content type not supported"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "422",
            description = "Unprocessable Content",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "POST",
                                "status": 422,
                                "statusText": "Unprocessable Content",
                                "message": "Cannot process request content"
                            }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "429",
            description = "Too Many Requests",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class)),
                examples = @ExampleObject(
                    value =
                        """
                            {
                                "path": "/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f",
                                "method": "GET",
                                "status": 429,
                                "statusText": "Too Many Requests",
                                "message": "Rate limit exceeded"
                            }
                        """
                )
            )
        )
    })
    @GetMapping("id/{id}")
    public ResponseEntity<AgentDataModel> getAgentById(@PathVariable UUID id) {
        return ResponseEntity.ok(agentService.getAgentById(id));
    }

}