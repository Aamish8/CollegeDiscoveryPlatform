package com.demo.CollegeDiscoveryPlatform.specification;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import com.demo.CollegeDiscoveryPlatform.model.College;
import jakarta.persistence.criteria.Predicate;
public class CollegeSpecification {

    public static Specification<College> filter(
            String name,
            String location,
            Double maxFees,
            Double minRating) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (name != null && !name.isBlank()) {
                predicates.add(
                    cb.like(
                        cb.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                    )
                );
            }
            if (location != null && !location.isBlank()) {
                predicates.add(
                    cb.equal(
                        cb.lower(root.get("location")),
                        location.toLowerCase()
                    )
                );
            }
            if (maxFees != null) {
                predicates.add(
                    cb.lessThanOrEqualTo(root.get("fees"), maxFees)
                );
            }
            if (minRating != null) {
                predicates.add(
                    cb.greaterThanOrEqualTo(root.get("rating"), minRating)
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
