package cn.sh.ideal.mps.sdm5test;

import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class TestEntity {

    private Long id;

    private boolean active;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
