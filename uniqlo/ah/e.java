package ah;

import androidx.annotation.NonNull;

/* compiled from: FirebaseRemoteConfigSettings.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f1000a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1001b;

    /* compiled from: FirebaseRemoteConfigSettings.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f1002a = 60;

        /* renamed from: b, reason: collision with root package name */
        public long f1003b = com.google.firebase.remoteconfig.internal.b.f10142i;

        @NonNull
        public final void a(long j10) {
            if (j10 >= 0) {
                this.f1003b = j10;
                return;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j10 + " is an invalid argument");
        }
    }

    public e(a aVar) {
        this.f1000a = aVar.f1002a;
        this.f1001b = aVar.f1003b;
    }
}
