package cn.sh.ideal.mps.sdm5test;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

@Component
@NullMarked
public class StartupRunner implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);
    private final MongoTemplate mongoTemplate;
    private final TestEntityRepository testEntityRepository;

    public StartupRunner(MongoTemplate mongoTemplate,
                         TestEntityRepository testEntityRepository) {
        this.mongoTemplate = mongoTemplate;
        this.testEntityRepository = testEntityRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        long id = System.currentTimeMillis();

        TestEntity entity = new TestEntity();
        entity.setId(id);
        entity.setActive(true);
        mongoTemplate.insert(entity);

        try {
            try {
                testEntityRepository.findById(id);
                log.info("Mongorepository find successfully.");
            } catch (Exception e) {
                log.error("Mongorepository find failed.", e);
            }

            try {
                mongoTemplate.findOne(Query.query(Criteria.where("id").is(id)), TestEntity.class);
                log.info("MongoTemplate find successfully.");
            } catch (Exception e) {
                log.error("MongoTemplate find failed.", e);
            }
        } finally {
            mongoTemplate.remove(entity);
            log.info("Mongo delete successfully.");
        }
    }
}
