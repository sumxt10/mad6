# mad6 REST API Demo App

This Android app demonstrates REST API integration by fetching and displaying posts from:

- `https://jsonplaceholder.typicode.com/posts`

## What it demonstrates

- Public endpoint usage
- HTTP `GET` request via Retrofit
- JSON response parsing into Kotlin model objects
- Separation of concerns:
  - API service: `PostsApiService`
  - API client: `ApiClient`
  - Data repository: `PostsRepository`
  - UI state model: `PostsUiState`
  - UI rendering: `MainActivity` + `PostsAdapter`
- Loading, success, and error states with retry

## Main files

- `app/src/main/java/com/example/mad6/network/ApiClient.kt`
- `app/src/main/java/com/example/mad6/network/PostsApiService.kt`
- `app/src/main/java/com/example/mad6/model/Post.kt`
- `app/src/main/java/com/example/mad6/data/PostsRepository.kt`
- `app/src/main/java/com/example/mad6/ui/PostsUiState.kt`
- `app/src/main/java/com/example/mad6/ui/PostsAdapter.kt`
- `app/src/main/java/com/example/mad6/MainActivity.kt`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/layout/item_post.xml`

## Notes

- Internet permission is declared in `AndroidManifest.xml`.
- Dependencies are managed through `gradle/libs.versions.toml` and used in `app/build.gradle.kts`.

