package mk.ukim.finki.wp.laba.model.projections;

import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;

public interface BookSimpleProjection {
    Long getId();
    String getName();
    Category getCategory();
    State getState();
    Integer getAvailableCopies();
}
