package com.expense.tracker.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServerResponse {
    private String code;
    private boolean success;
    private String msg;
    private Object data;

}
