module com.myapp {
    requires java.sql;
    requires java.logging;

    exports com.myapp.api;
    exports com.myapp.model;

    opens com.myapp.internal to com.framework;
}
