package com.artemrogov.auth.dto;

import java.util.UUID;

public record ProfileDataResponse(UUID uuid, String email, String preferredUserName) {
}
