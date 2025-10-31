package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
/* loaded from: classes2.dex */
public final class y extends f0.e.d.f {

    /* renamed from: a, reason: collision with root package name */
    public final List<f0.e.d.AbstractC0013e> f825a;

    public y() {
        throw null;
    }

    public y(List list) {
        this.f825a = list;
    }

    @Override // af.f0.e.d.f
    @NonNull
    public final List<f0.e.d.AbstractC0013e> a() {
        return this.f825a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.e.d.f) {
            return this.f825a.equals(((f0.e.d.f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f825a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("RolloutsState{rolloutAssignments="), this.f825a, "}");
    }
}
