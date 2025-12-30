package com.expense.tracker.user.dto;

import com.expense.tracker.user.entity.RoleEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDTO {
    private Long id;
    private String name;

    public RoleDTO(RoleEntity role) {
        this.id = role.getId();
        this.name = role.getName();
    }
}