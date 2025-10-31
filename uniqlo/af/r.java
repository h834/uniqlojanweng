package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* loaded from: classes2.dex */
public final class r extends f0.e.d.a.b.AbstractC0008d {

    /* renamed from: a, reason: collision with root package name */
    public final String f777a;

    /* renamed from: b, reason: collision with root package name */
    public final int f778b;

    /* renamed from: c, reason: collision with root package name */
    public final List<f0.e.d.a.b.AbstractC0008d.AbstractC0009a> f779c;

    public r() {
        throw null;
    }

    public r(String str, int i10, List list) {
        this.f777a = str;
        this.f778b = i10;
        this.f779c = list;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d
    @NonNull
    public final List<f0.e.d.a.b.AbstractC0008d.AbstractC0009a> a() {
        return this.f779c;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d
    public final int b() {
        return this.f778b;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d
    @NonNull
    public final String c() {
        return this.f777a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b.AbstractC0008d)) {
            return false;
        }
        f0.e.d.a.b.AbstractC0008d abstractC0008d = (f0.e.d.a.b.AbstractC0008d) obj;
        if (this.f777a.equals(abstractC0008d.c()) && this.f778b == abstractC0008d.b() && this.f779c.equals(abstractC0008d.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f777a.hashCode() ^ 1000003) * 1000003) ^ this.f778b) * 1000003) ^ this.f779c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Thread{name=");
        sb2.append(this.f777a);
        sb2.append(", importance=");
        sb2.append(this.f778b);
        sb2.append(", frames=");
        return androidx.activity.b.i(sb2, this.f779c, "}");
    }
}
