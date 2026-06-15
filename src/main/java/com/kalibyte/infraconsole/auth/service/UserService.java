package com.kalibyte.infraconsole.auth.service;

import com.kalibyte.infraconsole.auth.entity.User;

public interface UserService {

    User getByEmail(String email);
}
