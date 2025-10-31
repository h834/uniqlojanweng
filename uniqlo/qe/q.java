package qe;

import android.os.HandlerThread;
import com.google.android.gms.internal.p002firebaseauthapi.zzg;
import yb.i2;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final ib.a f28418e = new ib.a("TokenRefresher", "FirebaseAuth:");

    /* renamed from: a, reason: collision with root package name */
    public volatile long f28419a;

    /* renamed from: b, reason: collision with root package name */
    public volatile long f28420b;

    /* renamed from: c, reason: collision with root package name */
    public final zzg f28421c;

    /* renamed from: d, reason: collision with root package name */
    public final i2 f28422d;

    public q(fe.f fVar) {
        f28418e.e("Initializing TokenRefresher", new Object[0]);
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        this.f28421c = new zzg(handlerThread.getLooper());
        fVar.a();
        this.f28422d = new i2(this, fVar.f13783b);
    }
}
