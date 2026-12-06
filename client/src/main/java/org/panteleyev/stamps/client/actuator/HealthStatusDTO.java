// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.client.actuator;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public record HealthStatusDTO(String status) {
    @JsonCreator
    public HealthStatusDTO(@JsonProperty("status") String status) {
        this.status = status;
    }
}
