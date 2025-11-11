package com.quality.config;

import com.quality.validation.ErrorCodeConstants;

import java.util.HashMap;
import java.util.Map;

/**
 * Builder for creating dynamic error examples based on HTTP method and error type.
 * Eliminates hardcoded error examples and generates context-aware error responses.
 * Each error example is tailored to the specific operation and resource type.
 */
public class ErrorExampleBuilder {

    /**
     * Builds a complete error example for a specific HTTP method, error code, and resource.
     * 
     * @param httpMethod The HTTP method (GET, POST, PUT, DELETE)
     * @param errorCode The HTTP status code (400, 404, 409)
     * @param resourceType The resource type (Priority, Project, Status)
     * @param resourcePath The API path (e.g., /priorities)
     * @return JSON string with formatted error example
     */
    public static String buildErrorExample(String httpMethod, int errorCode, String resourceType, String resourcePath) {
        Map<String, Object> errorDetail = new HashMap<>();
        
        errorDetail.put("timestamp", ExampleConstants.getTimestampExample());
        errorDetail.put("status", errorCode);
        errorDetail.put("error", getErrorDescription(errorCode));
        errorDetail.put("message", getMessage(httpMethod, errorCode, resourceType));
        errorDetail.put("typeCode", getTypeCode(errorCode));
        errorDetail.put("type", getType(errorCode));
        errorDetail.put("subtypeCode", getSubtypeCode(httpMethod, errorCode));
        errorDetail.put("subtype", getSubtype(httpMethod, errorCode));
        errorDetail.put("details", getDetails(httpMethod, errorCode, resourceType));
        errorDetail.put("path", getPath(httpMethod, errorCode, resourcePath));
        errorDetail.put("documentationUrl", getDocumentationUrl(httpMethod, errorCode));
        errorDetail.put("_links", getLinks(httpMethod, resourcePath));
        
        return buildJsonFromMap(errorDetail);
    }

    /**
     * Builds error example for 400 Bad Request (Header validation).
     * Adapts path and links based on HTTP method.
     * 
     * @param httpMethod The HTTP method (GET, POST, PUT, DELETE)
     * @param resourcePath The base resource path (e.g., "/priorities")
     * @param includeId Whether to include ID in the path (true for GET/{id}, PUT, DELETE)
     */
    public static String buildHeaderValidationError(String httpMethod, String resourcePath, boolean includeId) {
        // Determinar el path correcto
        String path = includeId 
            ? ExampleConstants.getPathWithId(resourcePath, ExampleConstants.EXAMPLE_EXISTING_ID)
            : resourcePath;
        
        // Construir self link dinámicamente
        String selfLink = "      \"self\": {\n" +
                         "        \"href\": \"" + path + "\"";
        if (!httpMethod.equals("GET")) {
            selfLink += ",\n        \"method\": \"" + httpMethod + "\"";
        }
        selfLink += "\n      }";
        
        return "{\n" +
               "  \"errors\": {\n" +
               "    \"timestamp\": \"" + ExampleConstants.getTimestampExample() + "\",\n" +
               "    \"status\": 400,\n" +
               "    \"error\": \"Bad Request\",\n" +
               "    \"message\": \"Missing x-correlation-id header\",\n" +
               "    \"typeCode\": \"" + ErrorCodeConstants.TYPE_CODE_HEADER + "\",\n" +
               "    \"type\": \"" + ErrorCodeConstants.TYPE_HEADER + "\",\n" +
               "    \"subtypeCode\": \"" + ErrorCodeConstants.SUBTYPE_CODE_MISSING + "\",\n" +
               "    \"subtype\": \"" + ErrorCodeConstants.SUBTYPE_MISSING + "\",\n" +
               "    \"details\": {\n" +
               "      \"problematicField\": \"x-correlation-id\",\n" +
               "      \"invalidValue\": \"Header value is missing or null\",\n" +
               "      \"correctFormat\": \"The value should be a valid UUID with exactly 36 characters.\",\n" +
               "      \"constraint\": \"Field is required and cannot be null\"\n" +
               "    },\n" +
               "    \"path\": \"" + path + "\",\n" +
               "    \"documentationUrl\": \"" + ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_MISSING + "\",\n" +
               "    \"_links\": {\n" +
               selfLink + ",\n" +
               "      \"documentation\": {\n" +
               "        \"href\": \"" + ErrorCodeConstants.DOCUMENTATION_BASE_URL + "\"\n" +
               "      }\n" +
               "    }\n" +
               "  }\n" +
               "}";
    }

    /**
     * Builds error example for 400 Bad Request (Request Body Validation).
     * Only applicable to POST and PUT methods that have request bodies.
     */
    public static String buildRequestBodyValidationError(String httpMethod, String resourceType, String resourcePath) {
        String path = httpMethod.equals("PUT") 
            ? ExampleConstants.getPathWithId(resourcePath, ExampleConstants.EXAMPLE_EXISTING_ID)
            : resourcePath;
        
        return "{\n" +
               "  \"errors\": {\n" +
               "    \"timestamp\": \"" + ExampleConstants.getTimestampExample() + "\",\n" +
               "    \"status\": 400,\n" +
               "    \"error\": \"Bad Request\",\n" +
               "    \"message\": \"Validation failed for field 'name': Name must be between 3 and 70 characters\",\n" +
               "    \"typeCode\": \"" + ErrorCodeConstants.TYPE_CODE_VALIDATION + "\",\n" +
               "    \"type\": \"" + ErrorCodeConstants.TYPE_VALIDATION + "\",\n" +
               "    \"subtypeCode\": \"" + ErrorCodeConstants.SUBTYPE_CODE_LENGTH_TOO_SHORT + "\",\n" +
               "    \"subtype\": \"" + ErrorCodeConstants.SUBTYPE_LENGTH_TOO_SHORT + "\",\n" +
               "    \"details\": {\n" +
               "      \"problematicField\": \"name\",\n" +
               "      \"invalidValue\": \"AB\",\n" +
               "      \"correctFormat\": \"Name must be between 3 and 70 characters\",\n" +
               "      \"constraint\": \"Size must be between 3 and 70\"\n" +
               "    },\n" +
               "    \"path\": \"" + path + "\",\n" +
               "    \"documentationUrl\": \"" + ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_LENGTH_TOO_SHORT + "\",\n" +
               "    \"_links\": {\n" +
               "      \"self\": {\n" +
               "        \"href\": \"" + path + "\",\n" +
               "        \"method\": \"" + httpMethod + "\"\n" +
               "      },\n" +
               "      \"list\": {\n" +
               "        \"href\": \"" + resourcePath + "\",\n" +
               "        \"method\": \"GET\"\n" +
               "      }\n" +
               "    }\n" +
               "  }\n" +
               "}";
    }

    /**
     * Builds error example for 404 Not Found.
     * Applicable to GET, PUT, and DELETE methods that access resources by ID.
     */
    public static String buildNotFoundError(String httpMethod, String resourceType, String resourcePath) {
        int exampleId = ExampleConstants.EXAMPLE_NOT_FOUND_ID;
        String pathWithId = ExampleConstants.getPathWithId(resourcePath, exampleId);
        
        String selfLink = "";
        if (httpMethod.equals("PUT") || httpMethod.equals("DELETE")) {
            selfLink = "      \"self\": {\n" +
                      "        \"href\": \"" + pathWithId + "\",\n" +
                      "        \"method\": \"" + httpMethod + "\"\n" +
                      "      },\n";
        }
        
        return "{\n" +
               "  \"errors\": {\n" +
               "    \"timestamp\": \"" + ExampleConstants.getTimestampExample() + "\",\n" +
               "    \"status\": 404,\n" +
               "    \"error\": \"Not Found\",\n" +
               "    \"message\": \"" + resourceType + " with ID " + exampleId + " not found\",\n" +
               "    \"typeCode\": \"" + ErrorCodeConstants.TYPE_CODE_RESOURCE + "\",\n" +
               "    \"type\": \"" + ErrorCodeConstants.TYPE_RESOURCE + "\",\n" +
               "    \"subtypeCode\": \"" + ErrorCodeConstants.SUBTYPE_CODE_NOT_FOUND_BY_ID + "\",\n" +
               "    \"subtype\": \"" + ErrorCodeConstants.SUBTYPE_NOT_FOUND_BY_ID + "\",\n" +
               "    \"details\": {\n" +
               "      \"problematicField\": \"id\",\n" +
               "      \"resourceType\": \"" + resourceType + "\",\n" +
               "      \"searchCriteria\": \"ID\",\n" +
               "      \"searchValue\": \"" + exampleId + "\",\n" +
               "      \"suggestion\": \"Verify the ID exists or retrieve the list of available resources\"\n" +
               "    },\n" +
               "    \"path\": \"" + pathWithId + "\",\n" +
               "    \"documentationUrl\": \"" + ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_NOT_FOUND_BY_ID + "\",\n" +
               "    \"_links\": {\n" +
               selfLink +
               "      \"list\": {\n" +
               "        \"href\": \"" + resourcePath + "\",\n" +
               "        \"method\": \"GET\"\n" +
               "      }\n" +
               "    }\n" +
               "  }\n" +
               "}";
    }

    /**
     * Builds error example for 409 Conflict (Duplicate value).
     * Only applicable to POST and PUT methods.
     */
    public static String buildConflictError(String httpMethod, String resourceType, String resourcePath) {
        String exampleName = getExampleResourceName(resourceType);
        String path = httpMethod.equals("PUT") 
            ? ExampleConstants.getPathWithId(resourcePath, ExampleConstants.EXAMPLE_EXISTING_ID)
            : resourcePath;
        
        return "{\n" +
               "  \"errors\": {\n" +
               "    \"timestamp\": \"" + ExampleConstants.getTimestampExample() + "\",\n" +
               "    \"status\": 409,\n" +
               "    \"error\": \"Conflict\",\n" +
               "    \"message\": \"" + resourceType + " with name '" + exampleName + "' already exists\",\n" +
               "    \"typeCode\": \"" + ErrorCodeConstants.TYPE_CODE_VALIDATION + "\",\n" +
               "    \"type\": \"" + ErrorCodeConstants.TYPE_VALIDATION + "\",\n" +
               "    \"subtypeCode\": \"" + ErrorCodeConstants.SUBTYPE_CODE_DUPLICATE_VALUE + "\",\n" +
               "    \"subtype\": \"" + ErrorCodeConstants.SUBTYPE_DUPLICATE_VALUE + "\",\n" +
               "    \"details\": {\n" +
               "      \"problematicField\": \"name\",\n" +
               "      \"invalidValue\": \"" + exampleName + "\",\n" +
               "      \"constraint\": \"Name must be unique\"\n" +
               "    },\n" +
               "    \"path\": \"" + path + "\",\n" +
               "    \"documentationUrl\": \"" + ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_DUPLICATE_VALUE + "\",\n" +
               "    \"_links\": {\n" +
               "      \"self\": {\n" +
               "        \"href\": \"" + path + "\",\n" +
               "        \"method\": \"" + httpMethod + "\"\n" +
               "      },\n" +
               "      \"list\": {\n" +
               "        \"href\": \"" + resourcePath + "\",\n" +
               "        \"method\": \"GET\"\n" +
               "      }\n" +
               "    }\n" +
               "  }\n" +
               "}";
    }

    // ========== Helper Methods ==========

    private static String getErrorDescription(int errorCode) {
        switch (errorCode) {
            case 400: return "Bad Request";
            case 404: return "Not Found";
            case 409: return "Conflict";
            default: return "Error";
        }
    }

    private static String getMessage(String httpMethod, int errorCode, String resourceType) {
        if (errorCode == 400) {
            return "Missing x-correlation-id header";
        } else if (errorCode == 404) {
            return resourceType + " with ID " + ExampleConstants.EXAMPLE_NOT_FOUND_ID + " not found";
        } else if (errorCode == 409) {
            return resourceType + " with name '" + getExampleResourceName(resourceType) + "' already exists";
        }
        return "Error occurred";
    }

    private static String getTypeCode(int errorCode) {
        if (errorCode == 400) {
            return ErrorCodeConstants.TYPE_CODE_HEADER;
        } else if (errorCode == 404) {
            return ErrorCodeConstants.TYPE_CODE_RESOURCE;
        } else if (errorCode == 409) {
            return ErrorCodeConstants.TYPE_CODE_VALIDATION;
        }
        return "TYP-000";
    }

    private static String getType(int errorCode) {
        if (errorCode == 400) {
            return ErrorCodeConstants.TYPE_HEADER;
        } else if (errorCode == 404) {
            return ErrorCodeConstants.TYPE_RESOURCE;
        } else if (errorCode == 409) {
            return ErrorCodeConstants.TYPE_VALIDATION;
        }
        return "unknown_error";
    }

    private static String getSubtypeCode(String httpMethod, int errorCode) {
        if (errorCode == 400) {
            return ErrorCodeConstants.SUBTYPE_CODE_MISSING;
        } else if (errorCode == 404) {
            return ErrorCodeConstants.SUBTYPE_CODE_NOT_FOUND_BY_ID;
        } else if (errorCode == 409) {
            return ErrorCodeConstants.SUBTYPE_CODE_DUPLICATE_VALUE;
        }
        return "SUB-000";
    }

    private static String getSubtype(String httpMethod, int errorCode) {
        if (errorCode == 400) {
            return ErrorCodeConstants.SUBTYPE_MISSING;
        } else if (errorCode == 404) {
            return ErrorCodeConstants.SUBTYPE_NOT_FOUND_BY_ID;
        } else if (errorCode == 409) {
            return ErrorCodeConstants.SUBTYPE_DUPLICATE_VALUE;
        }
        return "unknown_subtype";
    }

    private static Map<String, Object> getDetails(String httpMethod, int errorCode, String resourceType) {
        Map<String, Object> details = new HashMap<>();
        
        if (errorCode == 400) {
            details.put("problematicField", "x-correlation-id");
            details.put("invalidValue", "Header value is missing or null");
            details.put("correctFormat", "The value should be a valid UUID with exactly 36 characters.");
            details.put("constraint", "Field is required and cannot be null");
        } else if (errorCode == 404) {
            details.put("problematicField", "id");
            details.put("resourceType", resourceType);
            details.put("searchCriteria", "ID");
            details.put("searchValue", String.valueOf(ExampleConstants.EXAMPLE_NOT_FOUND_ID));
            details.put("suggestion", "Verify the ID exists or retrieve the list of available resources");
        } else if (errorCode == 409) {
            details.put("problematicField", "name");
            details.put("invalidValue", getExampleResourceName(resourceType));
            details.put("constraint", "Name must be unique");
        }
        
        return details;
    }

    private static String getPath(String httpMethod, int errorCode, String resourcePath) {
        if (errorCode == 404 || (errorCode == 400 && !httpMethod.equals("GET"))) {
            return ExampleConstants.getPathWithId(resourcePath, 
                errorCode == 404 ? ExampleConstants.EXAMPLE_NOT_FOUND_ID : ExampleConstants.EXAMPLE_EXISTING_ID);
        }
        return resourcePath;
    }

    private static String getDocumentationUrl(String httpMethod, int errorCode) {
        return ErrorCodeConstants.DOCUMENTATION_BASE_URL + getSubtypeCode(httpMethod, errorCode);
    }

    private static Map<String, Map<String, String>> getLinks(String httpMethod, String resourcePath) {
        Map<String, Map<String, String>> links = new HashMap<>();
        
        Map<String, String> selfLink = new HashMap<>();
        selfLink.put("href", resourcePath);
        if (!httpMethod.equals("GET")) {
            selfLink.put("method", httpMethod);
        }
        links.put("self", selfLink);
        
        if (!httpMethod.equals("GET")) {
            Map<String, String> listLink = new HashMap<>();
            listLink.put("href", resourcePath);
            listLink.put("method", "GET");
            links.put("list", listLink);
        }
        
        Map<String, String> docLink = new HashMap<>();
        docLink.put("href", ErrorCodeConstants.DOCUMENTATION_BASE_URL);
        links.put("documentation", docLink);
        
        return links;
    }

    private static String getExampleResourceName(String resourceType) {
        switch (resourceType) {
            case "Priority":
                return "High";
            case "Project":
                return "Quality Management System";
            case "Status":
                return "Active";
            default:
                return "Example";
        }
    }

    private static String buildJsonFromMap(Map<String, Object> data) {
        // This is a simplified JSON builder for demonstration
        // In production, use Jackson or similar library
        StringBuilder json = new StringBuilder("{\n  \"errors\": {\n");
        
        data.forEach((key, value) -> {
            json.append("    \"").append(key).append("\": ");
            if (value instanceof String) {
                json.append("\"").append(value).append("\"");
            } else if (value instanceof Map) {
                json.append(mapToJson((Map<?, ?>) value, 4));
            } else {
                json.append(value);
            }
            json.append(",\n");
        });
        
        // Remove last comma
        json.setLength(json.length() - 2);
        json.append("\n  }\n}");
        
        return json.toString();
    }

    private static String mapToJson(Map<?, ?> map, int indent) {
        StringBuilder json = new StringBuilder("{\n");
        String indentStr = " ".repeat(indent + 2);
        
        map.forEach((key, value) -> {
            json.append(indentStr).append("\"").append(key).append("\": ");
            if (value instanceof String) {
                json.append("\"").append(value).append("\"");
            } else if (value instanceof Map) {
                json.append(mapToJson((Map<?, ?>) value, indent + 2));
            } else {
                json.append(value);
            }
            json.append(",\n");
        });
        
        json.setLength(json.length() - 2);
        json.append("\n").append(" ".repeat(indent)).append("}");
        
        return json.toString();
    }

    private ErrorExampleBuilder() {
        // Private constructor to prevent instantiation
    }
}
