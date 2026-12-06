// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.backend.repository;

import org.panteleyev.stamps.backend.domain.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RegionRepository extends JpaRepository<RegionEntity, UUID> {
    Optional<RegionEntity> findByName(String name);
}
