# Split VR (for your Android phone)

Shows your phone's apps **twice, side by side** (left eye / right eye) for a VR box,
with a **START** and a **STOP** button.

How it works: the app makes a hidden second screen, runs a simple home screen (and your apps)
on it, and draws that screen twice. A free helper app called **Shizuku** gives it the special
permission needed to do this. No root.

---------------------------------------------------------------
## Step 1 - Get the app file (APK)

### Way A: GitHub (no Android Studio needed)
1. Make a free account at github.com and click **New repository** (name it `SplitVR`, Public or Private).
2. Unzip `SplitVR.zip`. In the new repository click **uploading an existing file** and drag in
   EVERYTHING from inside the `SplitVR` folder (make sure the `.github` folder goes up too).
   Click **Commit changes**.
3. Open the **Actions** tab. A build called "Build SplitVR APK" starts by itself
   (or click it, then **Run workflow**). Wait about 5 to 10 minutes for a green tick.
4. Click the finished run, scroll to **Artifacts**, download **SplitVR-apk**, unzip it
   and you get `app-debug.apk`.
5. If the build shows a red X, open it, copy the red error text and send it to me.

### Way B: Android Studio (on your laptop)
Open the `SplitVR` folder in Android Studio, wait for Gradle sync, then
**Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Step 2 - Install the APK
Copy `app-debug.apk` to your phone, tap it, and allow "install unknown apps" if asked.

## Step 3 - Set up Shizuku (once, then again after every phone restart)
1. Install the **Shizuku** app (Google Play, or github.com/RikkaApps/Shizuku/releases).
2. Follow the official guide at https://shizuku.rikka.app/ to start it with
   **Wireless debugging** (needs Android 11 or newer and a Wi-Fi connection).

## Step 4 - Use it
1. Open **Split VR**. If it says "Tap Allow Shizuku", tap it and press Allow.
2. When it says **Ready**, press **START**. The screen turns into two halves.
3. Put the phone in the VR box. Controls inside the split screen:
   - Touch either half = tap
   - Volume Up = Back
   - Volume Down = Home (your app grid)
   - Hold Volume Down = Stop
4. Outside the split screen, the **STOP** button also closes it.

---------------------------------------------------------------
## Honest limits (version 1)
- I could not run this on a real phone. The code compiles in my checks, but the hidden-screen
  part depends on your Android version and phone brand. Best on Android 13 or newer.
- If something fails, the app shows the error text. Long-press it to copy, then send it to me.
- It shows your apps on a hidden second screen. It does **not** copy your real home screen.
- Inside a VR box you cannot touch the phone. Next step I would add: a head-pointer
  cursor with a Volume-key click.
- No keyboard typing yet. Banking and other protected apps may show black.
