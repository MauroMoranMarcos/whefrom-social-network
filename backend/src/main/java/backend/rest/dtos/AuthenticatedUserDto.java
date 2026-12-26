package backend.rest.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AuthenticatedUserDto {

    private final String serviceToken;
    private final UserDto userDto;
    private final UserSettingsDto userSettingsDto;
    private final UserPointsDto userPointsDto;

    public AuthenticatedUserDto(String serviceToken, UserDto userDto, UserSettingsDto userSettingsDto,
                                UserPointsDto userPointsDto) {

        this.serviceToken = serviceToken;
        this.userDto = userDto;
        this.userSettingsDto = userSettingsDto;
        this.userPointsDto = userPointsDto;

    }

    public String getServiceToken() {
        return serviceToken;
    }

    @JsonProperty("user")
    public UserDto getUserDto() {
        return userDto;
    }

    @JsonProperty("userSettings")
    public UserSettingsDto getUserSettingsDto() {
        return userSettingsDto;
    }

    @JsonProperty("userPoints")
    public UserPointsDto getUserPointsDto() {
        return userPointsDto;
    }

}
