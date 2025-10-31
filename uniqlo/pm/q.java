package pm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterParams.kt */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f27706a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27707b;

    /* renamed from: c, reason: collision with root package name */
    public final gk.y f27708c;

    /* renamed from: d, reason: collision with root package name */
    public final gk.b0 f27709d;

    /* renamed from: e, reason: collision with root package name */
    public final List<gk.z> f27710e;

    /* renamed from: f, reason: collision with root package name */
    public final List<gk.a0> f27711f;

    /* JADX WARN: Multi-variable type inference failed */
    public q(String str, String str2, gk.y yVar, gk.b0 b0Var, List<? extends gk.z> list, List<? extends gk.a0> list2) {
        this.f27706a = str;
        this.f27707b = str2;
        this.f27708c = yVar;
        this.f27709d = b0Var;
        this.f27710e = list;
        this.f27711f = list2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r2, gk.y.f14869d) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z10;
        boolean z11;
        boolean z12;
        String str = this.f27707b;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            gk.y yVar = this.f27708c;
            if (yVar != null) {
                gk.y yVar2 = gk.y.f14869d;
            }
            gk.b0 b0Var = this.f27709d;
            if (b0Var == null || b0Var == gk.b0.NORMAL) {
                List<gk.z> list = this.f27710e;
                if (list != null && !list.isEmpty()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    List<gk.a0> list2 = this.f27711f;
                    if (list2 != null && !list2.isEmpty()) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (Intrinsics.a(this.f27706a, qVar.f27706a) && Intrinsics.a(this.f27707b, qVar.f27707b) && Intrinsics.a(this.f27708c, qVar.f27708c) && this.f27709d == qVar.f27709d && Intrinsics.a(this.f27710e, qVar.f27710e) && Intrinsics.a(this.f27711f, qVar.f27711f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int i10 = 0;
        String str = this.f27706a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f27707b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        gk.y yVar = this.f27708c;
        if (yVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = yVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        gk.b0 b0Var = this.f27709d;
        if (b0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = b0Var.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<gk.z> list = this.f27710e;
        if (list == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<gk.a0> list2 = this.f27711f;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreListFilterParams(skuCode=");
        sb2.append(this.f27706a);
        sb2.append(", keyword=");
        sb2.append(this.f27707b);
        sb2.append(", area1Code=");
        sb2.append(this.f27708c);
        sb2.append(", storeType=");
        sb2.append(this.f27709d);
        sb2.append(", storeItemCode=");
        sb2.append(this.f27710e);
        sb2.append(", parkingFlag=");
        return androidx.activity.b.i(sb2, this.f27711f, ")");
    }
}
