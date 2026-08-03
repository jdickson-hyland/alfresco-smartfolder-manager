# Alfresco Smart Folder Manager 1.0.0

Initial release of the Alfresco Smart Folder Manager, an Alfresco Content
Services extension that lets administrators visually design, version, and
deploy Smart Folder Templates from a Share Admin Console page — no hand-edited
JSON required.

## Features

- **Visual template designer** — build a Smart Folder hierarchy in a Share
  Admin Console page; each node has a name, description, FTS-Alfresco query,
  and filing rules.
- **Model-aware query builder** — browse deployed content models (types,
  aspects, properties) in a tree and insert data-type-aware FTS snippets at the
  cursor.
- **Versioned templates** — templates are stored as versioned JSON documents in
  `Data Dictionary > Smart Folder Templates`, with full version history and
  restore.
- **One-click deploy / undeploy** — deploying changes a template's type to the
  Alfresco built-in `smf:smartFolderTemplate` to activate it.
- **Validation** — structural and FTS-Alfresco query validation, with filing
  property QNames checked against the live dictionary.
- **REST API** — repository web scripts under
  `/alfresco/s/alfresco/smartfolders` backing all UI operations.

## Compatibility

- Alfresco Content Services 25.1.0 (Community)
- Alfresco Share 25.1.0.56
- Java 17
- Built with Alfresco SDK 4.11.0

## Artifacts

- **`alfresco-smartfolder-manager-platform-1.0.0.jar`** — repository tier;
  deploy to the ACS (`alfresco.war`) extension classpath.
- **`alfresco-smartfolder-manager-share-1.0.0.jar`** — Share tier;
  deploy to the Alfresco Share (`share.war`) extension classpath.

## Installation

1. Copy `alfresco-smartfolder-manager-platform-1.0.0.jar` into the ACS
   extension directory (e.g. `/usr/local/tomcat/webapps/alfresco/WEB-INF/lib`
   or the container's configured extension path) and restart the repository.
2. Copy `alfresco-smartfolder-manager-share-1.0.0.jar` into the Share
   extension directory (e.g. `/usr/local/tomcat/webapps/share/WEB-INF/lib`)
   and restart Share.
3. Ensure smart folders are enabled in ACS:

   ```properties
   smart.folders.enabled=true
   ```

4. Open the admin console:
   `http://<share-host>:<port>/share/page/console/admin-console/smartfolder-manager`
   (the bundled Docker dev stack serves Share on port `8180`)

## License

Apache License 2.0.
