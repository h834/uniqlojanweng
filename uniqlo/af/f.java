package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* loaded from: classes2.dex */
public final class f extends f0.d {

    /* renamed from: a, reason: collision with root package name */
    public final List<f0.d.a> f681a;

    /* renamed from: b, reason: collision with root package name */
    public final String f682b;

    public f() {
        throw null;
    }

    public f(List list, String str) {
        this.f681a = list;
        this.f682b = str;
    }

    @Override // af.f0.d
    @NonNull
    public final List<f0.d.a> a() {
        return this.f681a;
    }

    @Override // af.f0.d
    public final String b() {
        return this.f682b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.d)) {
            return false;
        }
        f0.d dVar = (f0.d) obj;
        if (this.f681a.equals(dVar.a())) {
            String str = this.f682b;
            if (str == null) {
                if (dVar.b() == null) {
                    return true;
                }
            } else if (str.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f681a.hashCode() ^ 1000003) * 1000003;
        String str = this.f682b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f681a);
        sb2.append(", orgId=");
        return a0.a.n(sb2, this.f682b, "}");
    }
}
