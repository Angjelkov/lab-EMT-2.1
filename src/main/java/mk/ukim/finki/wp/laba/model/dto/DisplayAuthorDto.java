package mk.ukim.finki.wp.laba.model.dto;

public record DisplayAuthorDto(
        String name,
        String surname,
        DisplayCountryDto country
) {
}
