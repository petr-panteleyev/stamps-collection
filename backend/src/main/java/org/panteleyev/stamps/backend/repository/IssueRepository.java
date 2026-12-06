// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.stamps.backend.repository;

import org.panteleyev.stamps.backend.domain.IssueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IssueRepository extends JpaRepository<IssueEntity, UUID> {
}
