package da;

import da.w;

/* compiled from: AutoValue_NetworkConnectionInfo.java */
/* loaded from: classes.dex */
public final class m extends w {

    /* renamed from: a, reason: collision with root package name */
    public final w.b f11906a;

    /* renamed from: b, reason: collision with root package name */
    public final w.a f11907b;

    public m(w.b bVar, w.a aVar) {
        this.f11906a = bVar;
        this.f11907b = aVar;
    }

    @Override // da.w
    public final w.a a() {
        return this.f11907b;
    }

    @Override // da.w
    public final w.b b() {
        return this.f11906a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        w.b bVar = this.f11906a;
        if (bVar != null ? bVar.equals(wVar.b()) : wVar.b() == null) {
            w.a aVar = this.f11907b;
            if (aVar == null) {
                if (wVar.a() == null) {
                    return true;
                }
            } else if (aVar.equals(wVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        w.b bVar = this.f11906a;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        w.a aVar = this.f11907b;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f11906a + ", mobileSubtype=" + this.f11907b + "}";
    }
}
