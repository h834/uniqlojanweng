package s;

import android.app.PendingIntent;
import android.os.IBinder;

/* compiled from: CustomTabsSessionToken.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b.a f30228a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f30229b;

    public c(b.a aVar, PendingIntent pendingIntent) {
        if (aVar == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f30228a = aVar;
        this.f30229b = pendingIntent;
    }

    public final IBinder a() {
        b.a aVar = this.f30228a;
        if (aVar != null) {
            return aVar.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    public final boolean equals(Object obj) {
        boolean z10;
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        PendingIntent pendingIntent = cVar.f30229b;
        boolean z11 = true;
        PendingIntent pendingIntent2 = this.f30229b;
        if (pendingIntent2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (pendingIntent != null) {
            z11 = false;
        }
        if (z10 != z11) {
            return false;
        }
        if (pendingIntent2 != null) {
            return pendingIntent2.equals(pendingIntent);
        }
        return a().equals(cVar.a());
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.f30229b;
        if (pendingIntent != null) {
            return pendingIntent.hashCode();
        }
        return a().hashCode();
    }
}
