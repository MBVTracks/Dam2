package com.example.hospitalcrud.domain.error;

import com.example.hospitalcrud.common.Constants;

public class FOREIGN_KEY extends DBError {
    public FOREIGN_KEY() {
        super(Constants.FOREIGN_KEY_ERROR);
    }
}
