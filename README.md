# aMuleRemote

aMule Remote for Android - v1.0.0

This is the source code for the Android application
[aMule Remote](https://play.google.com/store/apps/details?id=com.iukonline.amule.android.amuleremote).
aMule Remote used to be closed source, but I'm now publishing the code under
GNU GPL License.

aMule Remote needs maintenance in order to be compliant with Android 5.0+
and to support the upcoming 2.3.2 and 2.4 aMule releases. Anyone willing
to work on the needed enhancement please get in touch with me or just
branch the code, as long as you keep the proejct open source and the app free.

aMule Remote started as an Eclipse project but later moved to Android Studio.

The source code published here contains several enhancements, a GUI refactoring,
and some bug fixes, that have never been published on Play Store, due to
lack of time on my side.

## v1.0.0 - Maintained by [fushi-5](https://github.com/fushi-5)

This version is a community-maintained fork with the following improvements:

- **No ads**: All AdMob and tracking SDKs have been removed
- **Modern Android support**: Compatible with Android 14 / 15 / 16 (SDK 35, AndroidX)
- **Edge-to-edge UI fixed**: Status bar and navigation bar overlaps resolved
- **Local HTTP connections enabled**: Cleartext HTTP for modern aMule servers
- **Updated Help link**: Points to this GitHub repository
- **Modern settings**: Migrated to `androidx.preference` and `PreferenceFragmentCompat`

Repository: https://github.com/fushi-5/aMuleRemote

## Copyright

Copyright (c) 2012. Gianluca Vegetti - iuk@iukonline.com

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program.  If not, see <http://www.gnu.org/licenses/>.
