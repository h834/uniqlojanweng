package te;

import android.util.Log;
import androidx.annotation.NonNull;
import fe.f;
import h2.t0;
import xe.t;
import xe.w;

/* compiled from: FirebaseCrashlytics.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final w f31687a;

    public c(@NonNull w wVar) {
        this.f31687a = wVar;
    }

    @NonNull
    public static c a() {
        c cVar = (c) f.d().b(c.class);
        if (cVar != null) {
            return cVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public final void b(@NonNull String str) {
        w wVar = this.f31687a;
        wVar.getClass();
        wVar.f35652o.f37513a.a(new t(wVar, System.currentTimeMillis() - wVar.f35642d, str));
    }

    public final void c(@NonNull Throwable th2) {
        if (th2 == null) {
            Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
        } else {
            w wVar = this.f31687a;
            wVar.f35652o.f37513a.a(new m2.a(8, wVar, th2));
        }
    }

    public final void d(@NonNull String str, @NonNull String str2) {
        w wVar = this.f31687a;
        wVar.f35652o.f37513a.a(new t0(3, wVar, str, str2));
    }
}
