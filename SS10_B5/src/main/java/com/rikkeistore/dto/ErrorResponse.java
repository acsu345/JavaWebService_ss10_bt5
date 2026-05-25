package com.rikkeistore.dto;

public record ErrorResponse(String requestId, String status, String message, String path) {
}
