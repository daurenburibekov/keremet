package kz.keremet.market.model.catalog;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    private String slug;
    private Integer sort;
}
