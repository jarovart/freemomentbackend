package de.jarovart.freemoment.server.model.dtos.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserFullResponse extends UserResponse {
    private String aboutMe;
    private long likedLocationCount;
    private long joinedLocationCount;
    private long createdLocationCount;

    private UserFullResponse() {
        super();
    }

    public UserFullResponse(Long id, String username, String firstName, String lastName, ImageResponse profileImage,
                            String aboutMe, long likedLocationCount, long joinedLocationCount,
                            long createdLocationCount) {
        super(id, username, firstName, lastName, profileImage);
        this.aboutMe = aboutMe;
        this.likedLocationCount = likedLocationCount;
        this.joinedLocationCount = joinedLocationCount;
        this.createdLocationCount = createdLocationCount;

    }
}
