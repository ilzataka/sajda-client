# Build SAJDA CLIENT without installing Java, Gradle, or IntelliJ locally

This project includes a GitHub Actions workflow at `.github/workflows/build.yml`.

1. Create a new empty repository on GitHub.
2. Upload the project files and folders to the repository (the contents of this folder, including the hidden `.github` folder).
3. Open the repository's **Actions** tab. The workflow **Build SAJDA CLIENT** starts automatically after the upload/commit. If needed, select it and choose **Run workflow**.
4. Wait for the run to finish. If it succeeds, open the run and download the artifact named `sajda-client-fabric-1.21.11` from **Artifacts**.
5. Extract the artifact and copy the `.jar` into `%appdata%\\.minecraft\\mods`.

Requires Minecraft Java 1.21.11, Fabric Loader 0.18.1, and the matching Fabric API in the `mods` folder.

If the build fails, open the failed run and share the error log so the source can be corrected.
