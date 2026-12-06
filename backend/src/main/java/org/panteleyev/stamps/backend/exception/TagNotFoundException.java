// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.backend.exception;

import java.util.UUID;

public class TagNotFoundException extends RuntimeException {
    private final UUID id;

    public TagNotFoundException(UUID id) {
        this.id = id;
    }

    @Override
    public String getMessage() {
        return "Tag " + id + " not found";
    }
}
