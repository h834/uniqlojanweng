package ms;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionReference.java */
/* loaded from: classes2.dex */
public class h extends b implements g, ts.c {

    /* renamed from: i, reason: collision with root package name */
    public final int f23709i;

    /* renamed from: p, reason: collision with root package name */
    public final int f23710p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, r7);
        boolean z10;
        if ((i11 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23709i = i10;
        this.f23710p = i11 >> 1;
    }

    @Override // ms.b
    public final ts.a b() {
        z.f23717a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f23699d.equals(hVar.f23699d) && this.f23700e.equals(hVar.f23700e) && this.f23710p == hVar.f23710p && this.f23709i == hVar.f23709i && Intrinsics.a(this.f23697b, hVar.f23697b) && Intrinsics.a(d(), hVar.d())) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof ts.c)) {
            return false;
        }
        ts.a aVar = this.f23696a;
        if (aVar == null) {
            b();
            this.f23696a = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // ms.g
    public final int getArity() {
        return this.f23709i;
    }

    public final int hashCode() {
        int hashCode;
        if (d() == null) {
            hashCode = 0;
        } else {
            hashCode = d().hashCode() * 31;
        }
        return this.f23700e.hashCode() + a0.a.d(this.f23699d, hashCode, 31);
    }

    public final String toString() {
        ts.a aVar = this.f23696a;
        if (aVar == null) {
            b();
            this.f23696a = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f23699d;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return a0.f.i("function ", str, " (Kotlin reflection is not available)");
    }
}
