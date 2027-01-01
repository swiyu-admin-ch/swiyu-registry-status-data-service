# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## 1.4.14

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 44.3.0 to 44.6.1

## 1.4.13

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 44.1.0 to 44.3.0

## 1.4.12

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 43.1.0 to 44.1.0

### Fixed

- Override commons-codec:commons-codec to 1.23.0 to remediate SNYK-JAVA-COMMONSCODEC-22391319 (high)

## 1.4.11

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.9.0 to 43.1.0

### Removed

- Remove obsolete jaxb-runtime, jaxb-core and txw2 CVE overrides now managed by the parent

## 1.4.10

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.8.0 to 42.9.0

### Fixed

- Override tools.jackson.core:jackson-core and jackson-databind to 3.3.1 to remediate SNYK-JAVA-TOOLSJACKSONCORE-24426172 (high)

## 1.4.9

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.7.0 to 42.8.0

### Fixed

- Upgrade org.glassfish.jaxb:jaxb-runtime, jaxb-core and txw2 from 4.0.9 to 4.0.10 to remediate SNYK-JAVA-ORGGLASSFISHJAXB-20883142 (CVE-2026-92877) and drop the Snyk ignore

## 1.4.8

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.6.1 to 42.7.0

## 1.4.7

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.3.0 to 42.6.1

## 1.4.6

### Fixed

- Add ch.admin.bit.jeap:jeap-spring-boot-db-rhos-starter to evict pooled PostgreSQL connections that became
  read-only after a failover or switchover (SQLSTATE `25006`)

## 1.4.5

### Changed

- Change Ping controller comment for homogeneity

## 1.4.4

### Changed

- Re-create the Snyk ignore for SNYK-JAVA-ORGGLASSFISHJAXB-20883142 (CVE-2026-92877, XXE in jaxb-core); 4.0.9 is still the latest release and no fix is published, re-verified on 2026-12-08

## 1.4.3

### Changed

- Upgrade the container base image from bit-base-images-docker-hosted.nexus.bit.admin.ch/bit/eclipse-temurin:25-jre-ubi9-minimal
  to bit-base-images-docker-hosted.nexus.bit.admin.ch/bit/eclipse-temurin:25-jre-ubi10-minimal

## 1.4.2

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 42.0.0 to 42.3.0
- Remove the stale jaxb-core Snyk ignore SNYK-JAVA-ORGGLASSFISHJAXB-20883142, which no longer matches any
  finding (the dependency tree no longer contains jaxb-core)
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings

## 1.4.1

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 41.45.1 to 42.0.0
- Remove the postgresql 42.7.15 override: the parent now manages 42.7.15
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings. The
  unfixed jaxb-core XXE finding SNYK-JAVA-ORGGLASSFISHJAXB-20883142 stays ignored until 2027-01-16

## 1.4.0

### Added

- Add a `GET /ping` endpoint that answers with an empty `200 OK` response (IF-003.003) without authentication

## 1.3.29

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 41.45.0 to 41.45.1
- Keep the postgresql 42.7.15 override: the parent still manages 42.7.14
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings. The
  unfixed jaxb-core XXE finding SNYK-JAVA-ORGGLASSFISHJAXB-20883142 stays ignored until 2027-01-16
- Load Vault secrets as env variables in the entrypoint (needed for the MAV→Vault migration, EID-6952)

## 1.3.28

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 41.44.0 to 41.45.0
- Keep the postgresql 42.7.15 override: the parent still manages 42.7.14
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings. The
  unfixed jaxb-core XXE finding SNYK-JAVA-ORGGLASSFISHJAXB-20883142 stays ignored until 2027-01-16

## 1.3.27

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 41.42.0 to 41.44.0
- Remove the Spring Boot 4.1.3, Spring Framework 7.0.11 and Spring Security 7.1.3 overrides: the parent now
  manages Spring Boot 4.2.0, Spring Framework 7.1.0 and Spring Security 7.2.0
- Keep the postgresql 42.7.15 override: the parent still manages 42.7.14
- Re-scan the dependency tree and the container image with Snyk after the upgrade: no open high or critical
  findings. The unfixed jaxb-core XXE finding SNYK-JAVA-ORGGLASSFISHJAXB-20883142 stays ignored until
  2027-01-16

## 1.3.26

### Changed

- Upgrade ch.admin.bit.jeap:jeap-spring-boot-parent from 41.41.0 to 41.42.0
- Override postgresql to 42.7.15 to fix seven Snyk findings (four critical, three high) in
  org.postgresql:postgresql 42.7.14 (SQL injection, failing open, uncontrolled search path element)
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings. The
  Spring Boot 4.1.3, Spring Framework 7.0.11 and Spring Security 7.1.3 overrides stay in place because the
  jEAP parent 41.42.0 still manages Spring Boot 4.1.2

## 1.3.25

### Changed

- Override Spring Boot to 4.1.3, Spring Framework to 7.0.11 and Spring Security to 7.1.3 to fix seven Snyk
  findings (three critical, four high) in spring-boot-actuator, spring-boot-security, spring-beans,
  spring-core, spring-web, spring-security-core and spring-security-web; the latest jEAP parent still manages
  Spring Boot 4.1.2 and pins the Spring versions literally
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings

## 1.3.24

### Changed

- Update maven from 3.9.16 to 3.10.2
- Update postgres from 17.11 to 17.12
- Update org.sonarsource.scanner.maven:sonar-maven-plugin from 5.8.0.7211 to 5.9.0.7382
- Update org.apache.maven.plugins:maven-surefire-plugin from 3.6.0 to 3.6.1
- Update com.tngtech.archunit:archunit-junit5 from 1.5.0 to 1.5.1
- Update com.diffplug.spotless:spotless-maven-plugin from 3.10.2 to 3.12.0
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 41.37.0 to 41.41.0


## 1.3.23

### Changed

- Upgrade the jEAP Spring Boot parent from 41.36.0 to 41.37.0
- Re-scan the dependency tree and the container image with Snyk: no open high or critical findings. The
  jaxb-core XXE finding SNYK-JAVA-ORGGLASSFISHJAXB-20883142 stays ignored until 2027-01-16: 4.0.9 is still
  the latest jaxb-ri release

## 1.3.22

### Changed

- Upgrade the jEAP Spring Boot parent from 41.34.0 to 41.36.0
- Drop the expired ubi9 base-image curl and libacl Snyk ignores, which no longer match any finding in the
  container scan

## 1.3.21

### Changed

- Upgrade the jEAP Spring Boot parent from 41.33.0 to 41.34.0

## 1.3.20

### Changed

- Use single query on successful statuslist resolvance

## 1.3.19

### Changed

- Upgrade the jEAP Spring Boot parent from 41.31.0 to 41.33.0

## 1.3.18

### Changed

- Upgrade the jEAP Spring Boot parent from 41.30.0 to 41.31.0

## 1.3.17

### Changed

- Upgrade the jEAP Spring Boot parent from 41.28.0 to 41.30.0 and remove the obsolete Jackson overrides: the parent now
  manages Jackson 2.22.4 / 3.2.4

## 1.3.16

### Changed

- Upgrade the jEAP Spring Boot parent from 41.23.0 to 41.28.0 and remove the obsolete Tomcat and PostgreSQL overrides:
  the parent now manages Tomcat 11.0.27 and PostgreSQL 42.7.14

### Fixed

- Override Jackson to 2.22.4 / 3.2.4 to fix the critical deserialization findings
  SNYK-JAVA-COMFASTERXMLJACKSONCORE-21761837 and SNYK-JAVA-TOOLSJACKSONCORE-21761838

## 1.3.15

### Changed

- Optimize DB entries

## 1.3.14

### Fixed

- Override the embedded Tomcat to 11.0.27 to fix six Snyk findings on Tomcat 11.0.25 (four critical and two high,
  including CVE-2026-101356 and CVE-2026-101296); 11.0.26 was no longer sufficient

## 1.3.13

### Changed

- Upgrade the jEAP Spring Boot parent from 41.14.0 to 41.23.0

## 1.3.12

### Fixed

- Fix YAML formatting in .snyk ignore reason for SNYK-JAVA-ORGGLASSFISHJAXB-20883142 (colon in reason text broke
  parsing)

## 1.3.11

### Fixed

- Override PostgreSQL to 42.7.14 to fix Snyk high severity finding SNYK-JAVA-ORGPOSTGRESQL-20571163 (not failing
  securely / 'failing open' in requireAuth)

## 1.3.10

### Fixed

- Override Tomcat to 11.0.26 to fix Snyk critical severity finding SNYK-JAVA-ORGAPACHETOMCATEMBED-20552494
  (authentication bypass by alternate name)

## 1.3.9

### Changed

- Update jeap-spring-boot-parent 41.3.0 -> 41.14.0 to fix the Jackson CVEs reported by Snyk: jackson 2.x 2.22.2 ->
  2.22.3 and jackson 3.x 3.2.2 -> 3.2.3 are managed by the parent as of 41.13.0, so no CVE override is needed

## 1.3.8

### Added

- add GitHub action for SBOM generation

## 1.3.7

### Changed

- Update dependencies: jeap-spring-boot-parent 41.3.0, postgres 17.11, spotless-maven-plugin 3.10.2, archunit-junit5
  1.5.0, maven-compiler 3.16.0, maven-surefire-plugin 3.6.0, sonar-maven-plugin 5.8.0.7211

## 1.3.6

### Changed

- Updated jeap-spring-boot-parent -> 40.4.0

## 1.3.5

### Changed

- Updated dependencies

## 1.3.4

### Added

- Return HTTP 501 (Not Implemented) for requests to /api/v1/statuslist containing any query parameter, as no query
  parameter is supported (Token Status List specification)

## 1.3.3

### Changed

- Upgrade jeap-spring-boot-parent -> 37.5.0

## 1.3.2

### Changed

- Migrate to Spring Boot 4 (jeap-spring-boot-parent 33.11.0 -> 36.1.1)
- Bump logback override to 1.5.38 (definitive fix for CVE-2026-13006)
- Override tomcat.version to 11.0.23 to resolve CVE-2026-55955 (parent's default 11.0.22 was still affected); remove
  now-obsolete Snyk ignore

## 1.3.1

### Changed

- Update maven from 3.9.12 to 3.9.16
- Update org.apache.maven.plugins:maven-surefire-plugin from 3.5.5 to 3.5.6
- Update ch.qos.logback:logback-core from 1.5.36 to 1.5.37
- Update ch.qos.logback:logback-classic from 1.5.36 to 1.5.37
- Update com.tngtech.archunit:archunit-junit5 from 1.4.1 to 1.4.2
- Update com.diffplug.spotless:spotless-maven-plugin from 3.2.1 to 3.8.0

## 1.3.0

### Added

- Add support for local e2e tests

## 1.2.6

### Changed

- Update README.md file

## 1.2.5

### Fixed

- Override logback to 1.5.36 to resolve CVE-2026-13006 (expression injection in logback-core)

## 1.2.4

### Fixed

- Updated jeap-spring-boot-parent to 33.11.0 to resolve all HIGH and CRITICAL findings

## 1.2.3

### Fixed

- Updated jeap-spring-boot-parent to 33.2.0 to resolve tomcat CVEs

## 1.2.2

### Fixed

- Update jeap-spring-boot-parent to 31.4.0 to resolve CVE CVE-2026-22732

## 1.2.1

### Fix

- Increase jeap-spring-boot-parent version to 30.19.0 to resolve CVE GHSA-72hv-8253-57qq

## 1.2.0

### Changed

- updated java version to 25 and jeap-spring-boot-parent to 30.16.0

## 1.1.16

### Changed

- updated jeap-spring-boot-parent to 30.15.0
- enabled support for detailed health metrics

## 1.1.15

### Changed

- aligned maven wrapper config and removed unneeded jacoco config in pom.xml

## 1.1.14

### Changed

- Update postgres from 15.14 to 15.15
- Update com.diffplug.spotless:spotless-maven-plugin from 3.0.0 to 3.1.0
- Update org.jacoco:jacoco-maven-plugin from 0.8.13 to 0.8.14
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 27.2.0 to 28.3.0

## 1.1.13

### Changed

- Update maven from 3.9.10 to 3.9.11
- Update maven-wrapper from 3.3.2 to 3.3.4
- Update maven-wrapper from 3.3.2 to 3.3.4
- Update maven-wrapper from 3.3.2 to 3.3.4
- Update postgres from 15.13 to 15.14
- Update org.apache.maven.plugins:maven-surefire-plugin from 3.5.2 to 3.5.4
- Update org.apache.maven.plugins:maven-compiler-plugin from 3.14.0 to 3.14.1
- Update com.diffplug.spotless:spotless-maven-plugin from 2.45.0 to 3.0.0
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 26.68.0 to 27.2.0

## 1.1.12

### Other

- Added tests confirming that endpoints only expose datastore entries with status ACTIVE

## 1.1.11

### Changed

- Update maven from 3.9.9 to 3.9.10
- Update com.diffplug.spotless:spotless-maven-plugin from 2.44.4 to 2.45.0
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 26.50.1 to 26.68.0

## 1.1.10

### Other

- Downgrade maven-surefire-plugin due to archunit incompatibility

## 1.1.9

### Other

- Update Interface Summaries

## 1.1.8

### Changed

- Update org.apache.maven.plugins:maven-surefire-plugin from 3.5.2 to 3.5.3
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 26.50.0 to 26.50.1

## 1.1.7

### Changed

- Downgrade maven-sunfire-plugin due to archunit incompatibility

## 1.1.6

### Changed

- Update maven from 3.9.6 to 3.9.9
- Update postgres from 15.8 to 15.13
- Update org.apache.maven.plugins:maven-compiler-plugin from 3.12.1 to 3.14.0
- Update com.tngtech.archunit:archunit-junit5 from 1.4.0 to 1.4.1
- Update org.jacoco:jacoco-maven-plugin from 0.8.9 to 0.8.13
- Update ch.admin.bit.jeap:jeap-spring-boot-parent from 26.48.0 to 26.50.0

## 1.1.5

### Other

- Added spotless plugin

## 1.1.4

### Changed

- dependency updates (jeap)

## 1.1.3

### Fixed

- fixed api description of /api/v1/statuslist

## 1.1.2

### Changed

- internal improvements for local development

## 1.1.1

### Changed

- jeapyfied service according to checklist

## 1.1.0

### Added

- Extending prometheus export with metrics for build

## 1.0.0

- Initial Release 
