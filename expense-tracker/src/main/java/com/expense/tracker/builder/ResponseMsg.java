package com.expense.tracker.builder;

import com.expense.tracker.constant.CommonConstant;
import com.expense.tracker.dto.ServerResponse;

public class ResponseMsg {
    public static ServerResponse success(String msg) {
        ServerResponse serverResponse = new ServerResponse();
        serverResponse.setCode(CommonConstant.Status.SUCCESS);
        serverResponse.setSuccess(true);
        serverResponse.setMsg(msg);

        return serverResponse;
    }

    public static ServerResponse success(Object obj, String msg) {
        ServerResponse serverResponse = new ServerResponse();
        serverResponse.setCode(CommonConstant.Status.SUCCESS);
        serverResponse.setSuccess(true);
        serverResponse.setMsg(msg);
        serverResponse.setData(obj);

        return serverResponse;
    }

    public static ServerResponse failed(String msg) {
        ServerResponse serverResponse = new ServerResponse();
        serverResponse.setCode(CommonConstant.Status.FAILED);
        serverResponse.setSuccess(false);
        serverResponse.setMsg(msg);

        return serverResponse;
    }
}
