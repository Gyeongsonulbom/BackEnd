package com.library.gyeongsonulbom.dto.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.library.gyeongsonulbom.common.Role;
import com.library.gyeongsonulbom.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ChangeResponseFromUserList {
    private Long userId;
    private String userName;

    @JsonIgnore
    private Role role;

    public static ChangeResponseFromUserList from(User user) {
        return ChangeResponseFromUserList.builder()
                .userId(user.getId())
                .userName(user.getUserName())
                .role(user.getRole())
                .build();
    }
}
