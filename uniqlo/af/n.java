package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* loaded from: classes2.dex */
public final class n extends f0.e.d.a.b {

    /* renamed from: a, reason: collision with root package name */
    public final List<f0.e.d.a.b.AbstractC0008d> f760a;

    /* renamed from: b, reason: collision with root package name */
    public final f0.e.d.a.b.AbstractC0007b f761b;

    /* renamed from: c, reason: collision with root package name */
    public final f0.a f762c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.e.d.a.b.c f763d;

    /* renamed from: e, reason: collision with root package name */
    public final List<f0.e.d.a.b.AbstractC0006a> f764e;

    public n() {
        throw null;
    }

    public n(List list, f0.e.d.a.b.AbstractC0007b abstractC0007b, f0.a aVar, f0.e.d.a.b.c cVar, List list2) {
        this.f760a = list;
        this.f761b = abstractC0007b;
        this.f762c = aVar;
        this.f763d = cVar;
        this.f764e = list2;
    }

    @Override // af.f0.e.d.a.b
    public final f0.a a() {
        return this.f762c;
    }

    @Override // af.f0.e.d.a.b
    @NonNull
    public final List<f0.e.d.a.b.AbstractC0006a> b() {
        return this.f764e;
    }

    @Override // af.f0.e.d.a.b
    public final f0.e.d.a.b.AbstractC0007b c() {
        return this.f761b;
    }

    @Override // af.f0.e.d.a.b
    @NonNull
    public final f0.e.d.a.b.c d() {
        return this.f763d;
    }

    @Override // af.f0.e.d.a.b
    public final List<f0.e.d.a.b.AbstractC0008d> e() {
        return this.f760a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b)) {
            return false;
        }
        f0.e.d.a.b bVar = (f0.e.d.a.b) obj;
        List<f0.e.d.a.b.AbstractC0008d> list = this.f760a;
        if (list != null ? list.equals(bVar.e()) : bVar.e() == null) {
            f0.e.d.a.b.AbstractC0007b abstractC0007b = this.f761b;
            if (abstractC0007b != null ? abstractC0007b.equals(bVar.c()) : bVar.c() == null) {
                f0.a aVar = this.f762c;
                if (aVar != null ? aVar.equals(bVar.a()) : bVar.a() == null) {
                    if (this.f763d.equals(bVar.d()) && this.f764e.equals(bVar.b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        List<f0.e.d.a.b.AbstractC0008d> list = this.f760a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        f0.e.d.a.b.AbstractC0007b abstractC0007b = this.f761b;
        if (abstractC0007b == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = abstractC0007b.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        f0.a aVar = this.f762c;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return ((((i10 ^ i12) * 1000003) ^ this.f763d.hashCode()) * 1000003) ^ this.f764e.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Execution{threads=");
        sb2.append(this.f760a);
        sb2.append(", exception=");
        sb2.append(this.f761b);
        sb2.append(", appExitInfo=");
        sb2.append(this.f762c);
        sb2.append(", signal=");
        sb2.append(this.f763d);
        sb2.append(", binaries=");
        return androidx.activity.b.i(sb2, this.f764e, "}");
    }
}
