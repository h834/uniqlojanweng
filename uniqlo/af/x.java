package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
/* loaded from: classes2.dex */
public final class x extends f0.e.d.AbstractC0013e.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f823a;

    /* renamed from: b, reason: collision with root package name */
    public final String f824b;

    public x(String str, String str2) {
        this.f823a = str;
        this.f824b = str2;
    }

    @Override // af.f0.e.d.AbstractC0013e.b
    @NonNull
    public final String a() {
        return this.f823a;
    }

    @Override // af.f0.e.d.AbstractC0013e.b
    @NonNull
    public final String b() {
        return this.f824b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.AbstractC0013e.b)) {
            return false;
        }
        f0.e.d.AbstractC0013e.b bVar = (f0.e.d.AbstractC0013e.b) obj;
        if (this.f823a.equals(bVar.a()) && this.f824b.equals(bVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f823a.hashCode() ^ 1000003) * 1000003) ^ this.f824b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f823a);
        sb2.append(", variantId=");
        return a0.a.n(sb2, this.f824b, "}");
    }
}
