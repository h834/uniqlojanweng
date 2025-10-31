package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel versionedParcel) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        a5.c cVar = audioAttributesCompat.f3793a;
        if (versionedParcel.h(1)) {
            cVar = versionedParcel.n();
        }
        audioAttributesCompat.f3793a = (AudioAttributesImpl) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f3793a;
        versionedParcel.o(1);
        versionedParcel.w(audioAttributesImpl);
    }
}
