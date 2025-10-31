package of;

import java.util.ArrayList;
import java.util.List;

/* compiled from: AutoValue_HeartBeatResult.java */
/* loaded from: classes2.dex */
public final class a extends g {

    /* renamed from: a, reason: collision with root package name */
    public final String f25817a;

    /* renamed from: b, reason: collision with root package name */
    public final List<String> f25818b;

    public a(String str, ArrayList arrayList) {
        if (str != null) {
            this.f25817a = str;
            this.f25818b = arrayList;
            return;
        }
        throw new NullPointerException("Null userAgent");
    }

    @Override // of.g
    public final List<String> a() {
        return this.f25818b;
    }

    @Override // of.g
    public final String b() {
        return this.f25817a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f25817a.equals(gVar.b()) && this.f25818b.equals(gVar.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25817a.hashCode() ^ 1000003) * 1000003) ^ this.f25818b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HeartBeatResult{userAgent=");
        sb2.append(this.f25817a);
        sb2.append(", usedDates=");
        return androidx.activity.b.i(sb2, this.f25818b, "}");
    }
}
