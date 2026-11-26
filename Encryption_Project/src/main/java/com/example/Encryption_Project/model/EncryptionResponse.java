package com.example.Encryption_Project.model;

import java.util.Objects;

public class EncryptionResponse {

    private final String originalText;
    private final String transformedText;
    private final String operation; // "encrypt" or "decrypt"

    // 1. CONSTRUCTOR
    public EncryptionResponse(String originalText, String transformedText, String operation) {
        // TODO: Assign the constructor parameters to the class fields
        this.originalText = originalText;
        this.transformedText = transformedText;
        this.operation = operation;
    }

    // 2. GETTERS

    public String getOriginalText() {
        // TODO: Return the original text field
        return originalText;
    }

    public String getTransformedText() {
        // TODO: Return the transformed text field
        return transformedText;
    }

    public String getOperation() {
        // TODO: Return the operation type (encrypt/decrypt)
        return operation;
    }
}


