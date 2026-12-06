// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.backend.exception;

import org.panteleyev.stamps.backend.domain.IssueItemType;

import java.util.UUID;

public class StampNotFoundException extends IssueItemNotFoundException {
    public StampNotFoundException(UUID id) {
        super(id, IssueItemType.STAMP);
    }
}
