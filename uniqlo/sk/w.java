package sk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<Integer, v> f31114a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<s0> f31115b;

    /* renamed from: c, reason: collision with root package name */
    public final List<t> f31116c;

    public w(@NotNull List floatingTickers, List list, @NotNull HashMap items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(floatingTickers, "floatingTickers");
        this.f31114a = items;
        this.f31115b = floatingTickers;
        this.f31116c = list;
    }

    @NotNull
    public final v a(int i10) {
        v vVar = this.f31114a.get(Integer.valueOf(i10));
        if (vVar == null) {
            return new v(zr.b0.f39229a);
        }
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (Intrinsics.a(this.f31114a, wVar.f31114a) && Intrinsics.a(this.f31115b, wVar.f31115b) && Intrinsics.a(this.f31116c, wVar.f31116c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int c10 = a2.p.c(this.f31115b, this.f31114a.hashCode() * 31, 31);
        List<t> list = this.f31116c;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return c10 + hashCode;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HomeBusinessModelMap(items=");
        sb2.append(this.f31114a);
        sb2.append(", floatingTickers=");
        sb2.append(this.f31115b);
        sb2.append(", genders=");
        return androidx.activity.b.i(sb2, this.f31116c, ")");
    }

    public /* synthetic */ w(HashMap hashMap) {
        this(new ArrayList(), null, hashMap);
    }
}
