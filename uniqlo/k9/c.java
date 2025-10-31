package k9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountResult.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("bankAccounts")
    private final List<f> f20662a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("creditCards")
    private final List<k> f20663b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("dPay")
    private final List<m> f20664c;

    public c(List<f> list, List<k> list2, List<m> list3) {
        this.f20662a = list;
        this.f20663b = list2;
        this.f20664c = list3;
    }

    public final List<f> a() {
        return this.f20662a;
    }

    public final List<k> b() {
        return this.f20663b;
    }

    public final List<m> c() {
        return this.f20664c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f20662a, cVar.f20662a) && Intrinsics.a(this.f20663b, cVar.f20663b) && Intrinsics.a(this.f20664c, cVar.f20664c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        List<f> list = this.f20662a;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<k> list2 = this.f20663b;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<m> list3 = this.f20664c;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccountResult(bankAccounts=");
        sb2.append(this.f20662a);
        sb2.append(", creditCards=");
        sb2.append(this.f20663b);
        sb2.append(", dPay=");
        return ag.x.j(sb2, this.f20664c, ')');
    }
}
