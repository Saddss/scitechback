package com.app.scitech.common.convention.exception;


import com.app.scitech.common.convention.errorcode.BaseErrorCode;
import com.app.scitech.common.convention.errorcode.IErrorCode;

public class UserException extends AbstractException {

    public UserException(String msg){
        this(msg, null, BaseErrorCode.CLIENT_ERROR);
    }

    public UserException(String msg, IErrorCode errorCode){
        this(msg, null, errorCode);
    }

    public UserException(String message, Throwable throwable, IErrorCode errorCode) {
        super(message, throwable, errorCode);
    }

    @Override
    public String toString() {
        return "UserException{" +
                "code='" + errorCode + "'," +
                "message='" + errorMessage + "'" +
                '}';
    }

}
