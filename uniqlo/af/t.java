package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
/* loaded from: classes2.dex */
public final class t extends f0.e.d.a.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f791a;

    /* renamed from: b, reason: collision with root package name */
    public final int f792b;

    /* renamed from: c, reason: collision with root package name */
    public final int f793c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f794d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.a.c.AbstractC0011a {

        /* renamed from: a, reason: collision with root package name */
        public String f795a;

        /* renamed from: b, reason: collision with root package name */
        public int f796b;

        /* renamed from: c, reason: collision with root package name */
        public int f797c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f798d;

        /* renamed from: e, reason: collision with root package name */
        public byte f799e;

        public final t a() {
            String str;
            if (this.f799e == 7 && (str = this.f795a) != null) {
                return new t(str, this.f796b, this.f797c, this.f798d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f795a == null) {
                sb2.append(" processName");
            }
            if ((this.f799e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f799e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f799e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public t(String str, int i10, int i11, boolean z10) {
        this.f791a = str;
        this.f792b = i10;
        this.f793c = i11;
        this.f794d = z10;
    }

    @Override // af.f0.e.d.a.c
    public final int a() {
        return this.f793c;
    }

    @Override // af.f0.e.d.a.c
    public final int b() {
        return this.f792b;
    }

    @Override // af.f0.e.d.a.c
    @NonNull
    public final String c() {
        return this.f791a;
    }

    @Override // af.f0.e.d.a.c
    public final boolean d() {
        return this.f794d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.c)) {
            return false;
        }
        f0.e.d.a.c cVar = (f0.e.d.a.c) obj;
        if (this.f791a.equals(cVar.c()) && this.f792b == cVar.b() && this.f793c == cVar.a() && this.f794d == cVar.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f791a.hashCode() ^ 1000003) * 1000003) ^ this.f792b) * 1000003) ^ this.f793c) * 1000003;
        if (this.f794d) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f791a);
        sb2.append(", pid=");
        sb2.append(this.f792b);
        sb2.append(", importance=");
        sb2.append(this.f793c);
        sb2.append(", defaultProcess=");
        return a0.f.m(sb2, this.f794d, "}");
    }
}
