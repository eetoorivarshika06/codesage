package com.codesage.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Shared primary key. Equality uses the id so two persistence contexts that
 * loaded the same row compare as equal. hashCode stays on the class, not the id,
 * because the id is null until the INSERT returns and a changing hashCode
 * would break a HashSet that already contains the instance.
 */
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || other.getClass() != getClass()) {
            return false;
        }
        Long otherId = ((BaseEntity) other).id;
        return id != null && id.equals(otherId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
