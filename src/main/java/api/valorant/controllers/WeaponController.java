package api.valorant.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.valorant.exceptions.ErrorResponse;
import api.valorant.models.AllWeaponsDataModel;
import api.valorant.models.WeaponDataModel;
import api.valorant.services.WeaponService;

import java.util.UUID;

@Tag(name = "Weapon Controller", description = "Request controller for weapons")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/valorant/weapons")
public class WeaponController {
    private final WeaponService weaponService;

    @Operation(
        summary = "Retrieve weapon by ID",
        description = "Fetches a specific weapon by its UUID.",
        tags = {"Weapon Controller"},
        parameters = {
            @Parameter(
                name = "id",
                description = "Weapon identifier code",
                required = true,
                example = "63e6c2b6-4a8e-869c-3d4c-e38355226584"
            )
        }
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Weapon retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = WeaponDataModel.class),
                examples = @ExampleObject(
                    value =
                        """
                        {
                            "weapon": {
                                "id": "63e6c2b6-4a8e-869c-3d4c-e38355226584",
                                "name": "Odin",
                                "category": "Heavy"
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
                        "path": "/api/valorant/weapons/id/abc",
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
                        "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                examples = @ExampleObject(
                    value =
                        """
                        {
                            "path": "/api/valorant/weapons/id/00000000-0000-0000-0000-000000000000",
                            "method": "GET",
                            "status": 404,
                            "statusText": "Not Found",
                            "message": "Weapon not found"
                        }
                        """
                )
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
                            "path": "/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584",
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
    @GetMapping("/id/{id}")
    public ResponseEntity<WeaponDataModel> getWeaponById(@PathVariable UUID id) {
        WeaponDataModel weaponDataModel = weaponService.getWeaponById(id);
        return ResponseEntity.ok(weaponDataModel);
    }


    @Operation(
        summary = "Retrieve all weapons",
        description = "Fetches all weapons available in the Valorant API.",
        tags = {"Weapon Controller"}
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Weapons retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AllWeaponsDataModel.class),
                examples = @ExampleObject(
                    value =
                        """
                        {
                            "weapons": [
                                {
                                    "id": "63e6c2b6-4a8e-869c-3d4c-e38355226584",
                                    "name": "Odin",
                                    "category": "Heavy"
                                },
                                {
                                    "id": "55d8a0f4-4274-ca67-fe2c-06ab45efdf58",
                                    "name": "Ares",
                                    "category": "Heavy"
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
                examples = @ExampleObject(
                    value =
                        """
                        {
                            "path": "/api/valorant/weapons",
                            "method": "GET",
                            "status": 400,
                            "statusText": "Bad Request",
                            "message": "Invalid request"
                        }
                        """
                )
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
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
                examples = @ExampleObject(
                    value =
                        """
                        {
                            "path": "/api/valorant/weapons",
                            "method": "GET",
                            "status": 404,
                            "statusText": "Not Found",
                            "message": "Weapons not found"
                        }
                        """
                )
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
                            "method": "GET",
                            "statusText": "Not Acceptable",
                            "status": 406,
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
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
                            "path": "/api/valorant/weapons",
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
    @GetMapping()
    public ResponseEntity<AllWeaponsDataModel> getAllWeapons() {
        AllWeaponsDataModel allWeaponsDataModel = weaponService.getAllWeapons();
        return ResponseEntity.ok(allWeaponsDataModel);
    }


}
 