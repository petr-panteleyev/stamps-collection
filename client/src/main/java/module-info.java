// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
module stamps.client {
    exports org.panteleyev.stamps.dto;
    exports org.panteleyev.stamps.client;
    exports org.panteleyev.stamps.client.actuator;

    requires java.net.http;

    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires com.fasterxml.jackson.datatype.jdk8;

    requires jakarta.annotation;
    requires org.jspecify;

    requires transitive org.panteleyev.functional;
}
