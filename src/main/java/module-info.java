import com.guicedee.activitymaster.cerialmaster.implementations.*;
import com.guicedee.activitymaster.fsdm.client.services.systems.IMasterSystem;
import com.guicedee.client.services.lifecycle.IGuiceConfigurator;
import com.guicedee.client.services.lifecycle.IGuiceModule;
import com.guicedee.client.services.config.IGuiceScanModuleInclusions;

module com.guicedee.activitymaster.cerialmaster {
    exports com.guicedee.activitymaster.cerialmaster.implementations;
    exports com.guicedee.activitymaster.cerialmaster.services;
    exports com.guicedee.activitymaster.cerialmaster.services.enumerations;
    exports com.guicedee.activitymaster.cerialmaster;
    exports com.guicedee.activitymaster.cerialmaster.rest;

    requires transitive com.guicedee.activitymaster.fsdm;
    requires static lombok;
    requires com.guicedee.activitymaster.cerialmaster.client;
    requires com.guicedee.rest.client;

    provides IGuiceModule with
            CerialMasterModule;
    provides IMasterSystem with
            CerialMasterSystem;
    provides IGuiceConfigurator with
            CerialMasterGuiceConfig;
    provides IGuiceScanModuleInclusions with
            CerialMasterInclusionModule;
    provides com.guicedee.vertx.graphql.services.IGraphQLSchemaProvider with
            com.guicedee.activitymaster.cerialmaster.implementations.graphql.CerialMasterGraphQLSchemaProvider;

    opens com.guicedee.activitymaster.cerialmaster to
            com.google.guice;
    opens com.guicedee.activitymaster.cerialmaster.implementations to
            com.google.guice;
    opens com.guicedee.activitymaster.cerialmaster.implementations.graphql to
            com.google.guice;
    opens com.guicedee.activitymaster.cerialmaster.services to
            com.google.guice,
            tools.jackson.databind;
    opens com.guicedee.activitymaster.cerialmaster.services.enumerations to
            com.google.guice,
            tools.jackson.databind;
    opens com.guicedee.activitymaster.cerialmaster.rest to
            com.google.guice,
            com.guicedee.rest,
            tools.jackson.databind,
            org.hibernate.reactive,
            net.bytebuddy;
}
