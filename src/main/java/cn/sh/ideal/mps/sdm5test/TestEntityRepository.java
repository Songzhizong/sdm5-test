package cn.sh.ideal.mps.sdm5test;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface TestEntityRepository extends MongoRepository<TestEntity, Long> {

}
