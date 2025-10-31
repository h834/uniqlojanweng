package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3796a = versionedParcel.j(audioAttributesImplBase.f3796a, 1);
        audioAttributesImplBase.f3797b = versionedParcel.j(audioAttributesImplBase.f3797b, 2);
        audioAttributesImplBase.f3798c = versionedParcel.j(audioAttributesImplBase.f3798c, 3);
        audioAttributesImplBase.f3799d = versionedParcel.j(audioAttributesImplBase.f3799d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        versionedParcel.t(audioAttributesImplBase.f3796a, 1);
        versionedParcel.t(audioAttributesImplBase.f3797b, 2);
        versionedParcel.t(audioAttributesImplBase.f3798c, 3);
        versionedParcel.t(audioAttributesImplBase.f3799d, 4);
    }
}
