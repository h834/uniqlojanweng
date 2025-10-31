package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* loaded from: classes2.dex */
public final class p extends f0.e.d.a.b.AbstractC0007b {

    /* renamed from: a, reason: collision with root package name */
    public final String f769a;

    /* renamed from: b, reason: collision with root package name */
    public final String f770b;

    /* renamed from: c, reason: collision with root package name */
    public final List<f0.e.d.a.b.AbstractC0008d.AbstractC0009a> f771c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.e.d.a.b.AbstractC0007b f772d;

    /* renamed from: e, reason: collision with root package name */
    public final int f773e;

    public p() {
        throw null;
    }

    public p(String str, String str2, List list, f0.e.d.a.b.AbstractC0007b abstractC0007b, int i10) {
        this.f769a = str;
        this.f770b = str2;
        this.f771c = list;
        this.f772d = abstractC0007b;
        this.f773e = i10;
    }

    @Override // af.f0.e.d.a.b.AbstractC0007b
    public final f0.e.d.a.b.AbstractC0007b a() {
        return this.f772d;
    }

    @Override // af.f0.e.d.a.b.AbstractC0007b
    @NonNull
    public final List<f0.e.d.a.b.AbstractC0008d.AbstractC0009a> b() {
        return this.f771c;
    }

    @Override // af.f0.e.d.a.b.AbstractC0007b
    public final int c() {
        return this.f773e;
    }

    @Override // af.f0.e.d.a.b.AbstractC0007b
    public final String d() {
        return this.f770b;
    }

    @Override // af.f0.e.d.a.b.AbstractC0007b
    @NonNull
    public final String e() {
        return this.f769a;
    }

    public final boolean equals(Object obj) {
        String str;
        f0.e.d.a.b.AbstractC0007b abstractC0007b;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b.AbstractC0007b)) {
            return false;
        }
        f0.e.d.a.b.AbstractC0007b abstractC0007b2 = (f0.e.d.a.b.AbstractC0007b) obj;
        if (this.f769a.equals(abstractC0007b2.e()) && ((str = this.f770b) != null ? str.equals(abstractC0007b2.d()) : abstractC0007b2.d() == null) && this.f771c.equals(abstractC0007b2.b()) && ((abstractC0007b = this.f772d) != null ? abstractC0007b.equals(abstractC0007b2.a()) : abstractC0007b2.a() == null) && this.f773e == abstractC0007b2.c()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f769a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        String str = this.f770b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f771c.hashCode()) * 1000003;
        f0.e.d.a.b.AbstractC0007b abstractC0007b = this.f772d;
        if (abstractC0007b != null) {
            i10 = abstractC0007b.hashCode();
        }
        return ((hashCode3 ^ i10) * 1000003) ^ this.f773e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f769a);
        sb2.append(", reason=");
        sb2.append(this.f770b);
        sb2.append(", frames=");
        sb2.append(this.f771c);
        sb2.append(", causedBy=");
        sb2.append(this.f772d);
        sb2.append(", overflowCount=");
        return a0.f.k(sb2, this.f773e, "}");
    }
}
