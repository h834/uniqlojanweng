package da;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AutoValue_BatchedLogRequest.java */
/* loaded from: classes.dex */
public final class d extends n {

    /* renamed from: a, reason: collision with root package name */
    public final List<u> f11873a;

    public d(ArrayList arrayList) {
        this.f11873a = arrayList;
    }

    @Override // da.n
    @NonNull
    public final List<u> a() {
        return this.f11873a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return this.f11873a.equals(((n) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f11873a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("BatchedLogRequest{logRequests="), this.f11873a, "}");
    }
}
