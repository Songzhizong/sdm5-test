package cn.sh.ideal.mps.sdm5test;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.TypeReference;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ImportRuntimeHints;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.util.List;

@EntityScan
@SpringBootApplication
@EnableMongoRepositories
@ImportRuntimeHints(Sdm5TestApplication.ApplicationRuntimeHintsRegistrar.class)
public class Sdm5TestApplication {

    @SuppressWarnings("UnnecessaryModifier")
    public static void main(String[] args) {
        SpringApplication.run(Sdm5TestApplication.class, args);
    }

    public static class ApplicationRuntimeHintsRegistrar implements RuntimeHintsRegistrar {

        @Override
        public void registerHints(@NonNull RuntimeHints hints, @Nullable ClassLoader classLoader) {
            List<TypeReference> types = List.of(
                    TypeReference.of(TestEntity.class)
            );
            hints.reflection().registerTypes(types, b -> b.withMembers(MemberCategory.values()));

        }
    }
}
