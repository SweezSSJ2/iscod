package fr.iscod.coworkia.dtos.responses;

import java.util.List;

public record LoginResponse(String username, List<String> roles) {
}
