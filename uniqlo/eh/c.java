package eh;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* compiled from: AutoValue_RolloutsState.java */
/* loaded from: classes2.dex */
public final class c extends e {

    /* renamed from: a, reason: collision with root package name */
    public final Set<d> f12967a;

    public c(HashSet hashSet) {
        this.f12967a = hashSet;
    }

    @Override // eh.e
    @NonNull
    public final Set<d> a() {
        return this.f12967a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f12967a.equals(((e) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f12967a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f12967a + "}";
    }
}
