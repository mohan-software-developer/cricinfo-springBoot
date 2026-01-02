package com.cricinfo.model.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RoleDetailResponse {

    private Long id;
    private String name;
}
