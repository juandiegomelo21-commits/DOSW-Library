package edu.eci.dosw.library.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "library")
public class LibraryProperties {

    private String name;
    private String version;
    private int maxLoansPerUser;
}
