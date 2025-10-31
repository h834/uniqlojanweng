package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* loaded from: classes2.dex */
public final class v extends f0.e.d.AbstractC0012d {

    /* renamed from: a, reason: collision with root package name */
    public final String f813a;

    public v(String str) {
        this.f813a = str;
    }

    @Override // af.f0.e.d.AbstractC0012d
    @NonNull
    public final String a() {
        return this.f813a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.AbstractC0012d) {
            return this.f813a.equals(((f0.e.d.AbstractC0012d) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f813a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a0.a.n(new StringBuilder("Log{content="), this.f813a, "}");
    }
}
