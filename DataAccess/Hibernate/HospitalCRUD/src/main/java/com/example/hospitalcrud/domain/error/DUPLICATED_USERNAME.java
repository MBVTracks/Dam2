package com.example.hospitalcrud.domain.error;

import com.example.hospitalcrud.common.Constants;

public class DUPLICATED_USERNAME extends DBError {
    public DUPLICATED_USERNAME() {
        super(Constants.DUPLICATED_USERNAME_ERROR);
    }
}
