package da;

import da.o;

/* compiled from: AutoValue_ClientInfo.java */
/* loaded from: classes.dex */
public final class e extends o {

    /* renamed from: a, reason: collision with root package name */
    public final o.a f11874a;

    /* renamed from: b, reason: collision with root package name */
    public final a f11875b;

    public e(o.a aVar, a aVar2) {
        this.f11874a = aVar;
        this.f11875b = aVar2;
    }

    @Override // da.o
    public final a a() {
        return this.f11875b;
    }

    @Override // da.o
    public final o.a b() {
        return this.f11874a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.a aVar = this.f11874a;
        if (aVar != null ? aVar.equals(oVar.b()) : oVar.b() == null) {
            a aVar2 = this.f11875b;
            if (aVar2 == null) {
                if (oVar.a() == null) {
                    return true;
                }
            } else if (aVar2.equals(oVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        o.a aVar = this.f11874a;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        a aVar2 = this.f11875b;
        if (aVar2 != null) {
            i10 = aVar2.hashCode();
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f11874a + ", androidClientInfo=" + this.f11875b + "}";
    }
}
