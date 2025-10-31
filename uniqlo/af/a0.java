package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* loaded from: classes2.dex */
public final class a0 extends f0.e.f {

    /* renamed from: a, reason: collision with root package name */
    public final String f615a;

    public a0(String str) {
        this.f615a = str;
    }

    @Override // af.f0.e.f
    @NonNull
    public final String a() {
        return this.f615a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.f) {
            return this.f615a.equals(((f0.e.f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f615a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a0.a.n(new StringBuilder("User{identifier="), this.f615a, "}");
    }
}
