package ah;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* compiled from: AutoValue_ConfigUpdate.java */
/* loaded from: classes2.dex */
public final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    public final Set<String> f989a;

    public a(HashSet hashSet) {
        this.f989a = hashSet;
    }

    @Override // ah.b
    @NonNull
    public final Set<String> a() {
        return this.f989a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f989a.equals(((b) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f989a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f989a + "}";
    }
}
