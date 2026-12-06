// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.desktop.model;

import java.util.UUID;

public record CollectionRegion(UUID id, String name, int startYear, int endYear) {
}
