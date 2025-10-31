package androidx.core.app;

import a5.c;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f3016a;
        if (versionedParcel.h(1)) {
            cVar = versionedParcel.n();
        }
        remoteActionCompat.f3016a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f3017b;
        if (versionedParcel.h(2)) {
            charSequence = versionedParcel.g();
        }
        remoteActionCompat.f3017b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f3018c;
        if (versionedParcel.h(3)) {
            charSequence2 = versionedParcel.g();
        }
        remoteActionCompat.f3018c = charSequence2;
        remoteActionCompat.f3019d = (PendingIntent) versionedParcel.l(remoteActionCompat.f3019d, 4);
        boolean z10 = remoteActionCompat.f3020e;
        if (versionedParcel.h(5)) {
            z10 = versionedParcel.e();
        }
        remoteActionCompat.f3020e = z10;
        boolean z11 = remoteActionCompat.f3021f;
        if (versionedParcel.h(6)) {
            z11 = versionedParcel.e();
        }
        remoteActionCompat.f3021f = z11;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        IconCompat iconCompat = remoteActionCompat.f3016a;
        versionedParcel.o(1);
        versionedParcel.w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f3017b;
        versionedParcel.o(2);
        versionedParcel.r(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f3018c;
        versionedParcel.o(3);
        versionedParcel.r(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f3019d;
        versionedParcel.o(4);
        versionedParcel.u(pendingIntent);
        boolean z10 = remoteActionCompat.f3020e;
        versionedParcel.o(5);
        versionedParcel.p(z10);
        boolean z11 = remoteActionCompat.f3021f;
        versionedParcel.o(6);
        versionedParcel.p(z11);
    }
}
