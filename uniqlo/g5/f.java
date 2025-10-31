package g5;

import android.app.Notification;
import androidx.annotation.NonNull;

/* compiled from: ForegroundInfo.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f14606a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14607b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f14608c;

    public f(int i10, int i11, @NonNull Notification notification) {
        this.f14606a = i10;
        this.f14608c = notification;
        this.f14607b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f14606a != fVar.f14606a || this.f14607b != fVar.f14607b) {
            return false;
        }
        return this.f14608c.equals(fVar.f14608c);
    }

    public final int hashCode() {
        return this.f14608c.hashCode() + (((this.f14606a * 31) + this.f14607b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f14606a + ", mForegroundServiceType=" + this.f14607b + ", mNotification=" + this.f14608c + '}';
    }
}
