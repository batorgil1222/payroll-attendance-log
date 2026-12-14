# payroll-attendance-log — audit trail for workers

## The problem

Records seasonal workers at a packing shed so payroll matches who actually turned up. Connectivity is poor and the handset is shared. Everything here is built to work offline.

## What this does

Logs every decision for the workers to an append-only file, with no images, and can purge by age.

`AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Try it

1. `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## FAQ

**Can it run on a cheap phone?**
It needs arm64 and a working front camera. Slower devices work if you raise the frame gap.

**Why no images in the log?**
You rarely need them to answer what happened, and you really do not want to store them if you can avoid it.

## More from FaceOnLive

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check. More on-device and server SDKs are at https://solutions.faceonlive.si.
