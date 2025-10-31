package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* loaded from: classes2.dex */
public final class m extends f0.e.d.a {

    /* renamed from: a, reason: collision with root package name */
    public final f0.e.d.a.b f746a;

    /* renamed from: b, reason: collision with root package name */
    public final List<f0.c> f747b;

    /* renamed from: c, reason: collision with root package name */
    public final List<f0.c> f748c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f749d;

    /* renamed from: e, reason: collision with root package name */
    public final f0.e.d.a.c f750e;

    /* renamed from: f, reason: collision with root package name */
    public final List<f0.e.d.a.c> f751f;

    /* renamed from: g, reason: collision with root package name */
    public final int f752g;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.a.AbstractC0005a {

        /* renamed from: a, reason: collision with root package name */
        public f0.e.d.a.b f753a;

        /* renamed from: b, reason: collision with root package name */
        public List<f0.c> f754b;

        /* renamed from: c, reason: collision with root package name */
        public List<f0.c> f755c;

        /* renamed from: d, reason: collision with root package name */
        public Boolean f756d;

        /* renamed from: e, reason: collision with root package name */
        public f0.e.d.a.c f757e;

        /* renamed from: f, reason: collision with root package name */
        public List<f0.e.d.a.c> f758f;

        /* renamed from: g, reason: collision with root package name */
        public int f759g;
        public byte h = 1;

        public a(f0.e.d.a aVar) {
            this.f753a = aVar.e();
            this.f754b = aVar.d();
            this.f755c = aVar.f();
            this.f756d = aVar.b();
            this.f757e = aVar.c();
            this.f758f = aVar.a();
            this.f759g = aVar.g();
        }

        public final m a() {
            f0.e.d.a.b bVar;
            if (this.h == 1 && (bVar = this.f753a) != null) {
                return new m(bVar, this.f754b, this.f755c, this.f756d, this.f757e, this.f758f, this.f759g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f753a == null) {
                sb2.append(" execution");
            }
            if ((1 & this.h) == 0) {
                sb2.append(" uiOrientation");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public m() {
        throw null;
    }

    public m(f0.e.d.a.b bVar, List list, List list2, Boolean bool, f0.e.d.a.c cVar, List list3, int i10) {
        this.f746a = bVar;
        this.f747b = list;
        this.f748c = list2;
        this.f749d = bool;
        this.f750e = cVar;
        this.f751f = list3;
        this.f752g = i10;
    }

    @Override // af.f0.e.d.a
    public final List<f0.e.d.a.c> a() {
        return this.f751f;
    }

    @Override // af.f0.e.d.a
    public final Boolean b() {
        return this.f749d;
    }

    @Override // af.f0.e.d.a
    public final f0.e.d.a.c c() {
        return this.f750e;
    }

    @Override // af.f0.e.d.a
    public final List<f0.c> d() {
        return this.f747b;
    }

    @Override // af.f0.e.d.a
    @NonNull
    public final f0.e.d.a.b e() {
        return this.f746a;
    }

    public final boolean equals(Object obj) {
        List<f0.c> list;
        List<f0.c> list2;
        Boolean bool;
        f0.e.d.a.c cVar;
        List<f0.e.d.a.c> list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a)) {
            return false;
        }
        f0.e.d.a aVar = (f0.e.d.a) obj;
        if (this.f746a.equals(aVar.e()) && ((list = this.f747b) != null ? list.equals(aVar.d()) : aVar.d() == null) && ((list2 = this.f748c) != null ? list2.equals(aVar.f()) : aVar.f() == null) && ((bool = this.f749d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && ((cVar = this.f750e) != null ? cVar.equals(aVar.c()) : aVar.c() == null) && ((list3 = this.f751f) != null ? list3.equals(aVar.a()) : aVar.a() == null) && this.f752g == aVar.g()) {
            return true;
        }
        return false;
    }

    @Override // af.f0.e.d.a
    public final List<f0.c> f() {
        return this.f748c;
    }

    @Override // af.f0.e.d.a
    public final int g() {
        return this.f752g;
    }

    @Override // af.f0.e.d.a
    public final a h() {
        return new a(this);
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = (this.f746a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        List<f0.c> list = this.f747b;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = (hashCode5 ^ hashCode) * 1000003;
        List<f0.c> list2 = this.f748c;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        Boolean bool = this.f749d;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 ^ hashCode3) * 1000003;
        f0.e.d.a.c cVar = this.f750e;
        if (cVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = cVar.hashCode();
        }
        int i14 = (i13 ^ hashCode4) * 1000003;
        List<f0.e.d.a.c> list3 = this.f751f;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return ((i14 ^ i10) * 1000003) ^ this.f752g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f746a);
        sb2.append(", customAttributes=");
        sb2.append(this.f747b);
        sb2.append(", internalKeys=");
        sb2.append(this.f748c);
        sb2.append(", background=");
        sb2.append(this.f749d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f750e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f751f);
        sb2.append(", uiOrientation=");
        return a0.f.k(sb2, this.f752g, "}");
    }
}
