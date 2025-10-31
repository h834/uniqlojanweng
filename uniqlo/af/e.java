package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* loaded from: classes2.dex */
public final class e extends f0.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f676a;

    /* renamed from: b, reason: collision with root package name */
    public final String f677b;

    public e(String str, String str2) {
        this.f676a = str;
        this.f677b = str2;
    }

    @Override // af.f0.c
    @NonNull
    public final String a() {
        return this.f676a;
    }

    @Override // af.f0.c
    @NonNull
    public final String b() {
        return this.f677b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.c)) {
            return false;
        }
        f0.c cVar = (f0.c) obj;
        if (this.f676a.equals(cVar.a()) && this.f677b.equals(cVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f676a.hashCode() ^ 1000003) * 1000003) ^ this.f677b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f676a);
        sb2.append(", value=");
        return a0.a.n(sb2, this.f677b, "}");
    }
}
