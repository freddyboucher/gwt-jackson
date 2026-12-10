# Releasing

## Publishing to Maven Central

The project's real groupId stays `com.github.nmorel.gwtjackson` in every POM
in this repo - that never changes. But Maven Central ties publishing rights
to a *verified namespace*, and the only one verified here is
`io.github.freddyboucher` (verified via the `freddyboucher` GitHub account).
So the same already-built jars get republished under different coordinates
through a small set of standalone wrapper projects in `central-publish/`,
one per published module (`gwt-jackson`, `gwt-jackson-guava`,
`gwt-jackson-jdk8`, `gwt-jackson-objectify`, `gwt-jackson-remotelogging`).
These wrappers are intentionally **not** listed in the root `pom.xml`'s
`<modules>` - they never participate in the normal build, and nothing about
the real module POMs changes.

Each wrapper has no sources of its own: it unpacks the real module's
already-built jar into its own `target/classes` (so the normal
`maven-jar-plugin` re-zips that exact class content as its main artifact)
and attaches the real module's sources/javadoc jars as classified artifacts
via `build-helper-maven-plugin`. The four extension wrappers
(`gwt-jackson-guava`, `gwt-jackson-jdk8`, `gwt-jackson-objectify`,
`gwt-jackson-remotelogging`) depend on the republished
`io.github.freddyboucher:gwt-jackson`, not the real
`com.github.nmorel.gwtjackson:gwt-jackson` (which is never published).

One-time setup (per machine, not committed to the repo):

1. A Sonatype Central Portal account (https://central.sonatype.com) with the
   `io.github.freddyboucher` namespace verified.
2. A user token generated from the Central Portal account, added to
   `~/.m2/settings.xml`:

   ```xml
   <servers>
     <server>
       <id>central</id>
       <username>TOKEN_USERNAME</username>
       <password>TOKEN_PASSWORD</password>
     </server>
   </servers>
   ```

3. A GPG key pair, with the public key published to a keyserver (e.g.
   `keys.openpgp.org`). The release build signs every artifact with it
   (`gpg-agent` handles the passphrase, or pass `-Dgpg.passphrase=...`).

To publish a release:

1. Bump the version off `-SNAPSHOT` to the release being published (e.g.
   `0.16.0`) in every real module POM - the root `pom.xml` and every
   `<parent><version>`/`<version>` in `gwt-jackson/pom.xml`,
   `extensions/pom.xml`, `extensions/guava/pom.xml`, `extensions/jdk8/pom.xml`,
   `extensions/objectify/pom.xml`, `extensions/remotelogging/pom.xml`, and
   `examples/pom.xml` (examples aren't published, but the reactor won't
   build otherwise since they depend on the bumped modules). Maven Central
   rejects `-SNAPSHOT` versions outright.

2. In each `central-publish/<module>/pom.xml`, update `<version>` and
   `<upstream.version>` to the same release version, and `<scm><tag>` if it
   should point at the release tag.

3. Build the real modules first, with sources and javadoc attached, in
   dependency order:

   ```
   mvn -pl gwt-jackson,extensions/guava,extensions/jdk8,extensions/objectify,extensions/remotelogging -am \
     clean package source:jar-no-fork javadoc:jar \
     -Dmaven.javadoc.failOnError=false -Ddoclint=none -DskipTests
   ```

4. Publish each wrapper, in dependency order (core before the extensions):

   ```
   mvn -f central-publish/gwt-jackson/pom.xml -Prelease clean deploy
   mvn -f central-publish/gwt-jackson-guava/pom.xml -Prelease clean deploy
   mvn -f central-publish/gwt-jackson-jdk8/pom.xml -Prelease clean deploy
   mvn -f central-publish/gwt-jackson-objectify/pom.xml -Prelease clean deploy
   mvn -f central-publish/gwt-jackson-remotelogging/pom.xml -Prelease clean deploy
   ```

   This signs the jar/sources/javadoc and uploads a bundle to the Central
   Portal, where it's validated automatically and published. Check progress
   at https://central.sonatype.com/publishing.

5. Once published, bump the real module POMs to the next `-SNAPSHOT`
   version so normal development resumes, and tag the release commit in git
   (e.g. `git tag 0.16.0`).
