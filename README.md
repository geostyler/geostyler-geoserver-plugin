# GeoStyler GeoServer extension

This extension integrates the GeoStyler UI into the GeoServer styles tab.

![Preview](./preview.png)


## Installation 🥳

To install the extension to your GeoServer just proceed as follows:

1. Go to the [releases page](https://github.com/geostyler/geostyler-geoserver-plugin/releases) and
   find a matching version (usually the [latest](https://github.com/geostyler/geostyler-geoserver-plugin/releases/latest)).
1. Download the <code>gs-geostyler-[[GeoStyler-version]]-[[GeoServer-version]].zip</code>
1. Extract the contents to your `WEB-INF/lib` directory of your GeoServer installation.
1. Restart GeoServer.

### GeoServer Cloud

The same jar works in [GeoServer Cloud](https://geoserver.org/geoserver-cloud/). Add it to the classpath of the
`webui` service, for example in a directory mounted at `/opt/additional_libs`:

```yaml
  webui:
    volumes:
      - ./plugins:/opt/additional_libs:ro
```

The other services do not need the jar. It is tested with GeoServer Cloud 3.0.3.

## Development 🏗️

Basically the plugin just includes the JavaScript resources of the GeoStyler into
a Wicket page which in turn will be rendered by the GeoServer. The lib files aren't
part of the repository and need to be packed into the plugin during build. To build
the plugin (including the JS sources), just execute:

```
mvn clean package
```

This will create a `gs-geostyler-<VERSION>-<GEOSERVER_VERSION>.jar` file inside the `target` directory
which can be copied to the GeoServer's lib directory. For testing purposes this
repository contains a dockerized GeoServer:

1. Copy the freshly created jar into the lib directory:

```
cp ./target/gs-geostyler-<VERSION>.jar ./docker/geoserver/additional_libs
```

1. Navigate to the `docker` directory and run GeoServer:

```
cd docker
docker compose up --build --force-recreate --remove-orphans
```

1. Open [http://localhost:8080/geoserver](http://localhost:8080/geoserver) and log in via `admin:geoserver`.

## Release 📰

Uses the [@terrestris/maven-semantic-release](https://github.com/terrestris/maven-semantic-release) plugin to create new releases automatically.

## <a name="funding"></a>Funding & financial sponsorship

Maintenance and further development of this code can be funded through the
[GeoStyler Open Collective](https://opencollective.com/geostyler). All contributions and
expenses can transparently be reviewed by anyone; you see what we use the donated money for.
Thank you for any financial support you give the GeoStyler project 💞
