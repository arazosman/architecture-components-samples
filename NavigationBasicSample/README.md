Android Architecture Components Navigation Basic Sample
==============================================

### Features

This sample showcases the following features of Jetpack Navigation 3 with Jetpack Compose:

 * Typed `@Serializable` `NavKey` routes and `rememberNavBackStack`
 * Hosting screens with `NavDisplay` and `entryProvider`
 * Global and per-entry screen transitions, including predictive back
 * Popping destinations from the back stack (`popUpTo`)
 * Typed route arguments (profile screen receives a `userName`)
 * Deep links (`www.example.com/user/{userName}` opens the profile screen with a synthetic back stack via `UriDeepLinkMatcher`)

### Screenshots
<img src="screenshot.png" height="400" alt="Screenshot"/>

### Tests

This sample contains Compose UI tests in `app/src/uiTest` that can run on device (or emulator) or on the host as JVM tests using Robolectric:

 * From the command line, run `./gradlew testDebugUnitTest`
 * For instrumented test builds, run `./gradlew assembleDebugAndroidTest`

License
-------

Copyright 2018 The Android Open Source Project, Inc.

Licensed to the Apache Software Foundation (ASF) under one or more contributor
license agreements.  See the NOTICE file distributed with this work for
additional information regarding copyright ownership.  The ASF licenses this
file to you under the Apache License, Version 2.0 (the "License"); you may not
use this file except in compliance with the License.  You may obtain a copy of
the License at

http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.  See the
License for the specific language governing permissions and limitations under
the License.
