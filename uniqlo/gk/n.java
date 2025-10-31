package gk;

import com.uniqlo.sg.catalogue.R;
import gk.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorData.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14835a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f14836b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14837c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f14838d;

    /* renamed from: e, reason: collision with root package name */
    public final o f14839e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final o.b f14840f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14841g;
    public final o.a h;

    public n(boolean z10, Integer num, String str, Integer num2, o oVar, @NotNull o.b origin, boolean z11) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f14835a = z10;
        this.f14836b = num;
        this.f14837c = str;
        this.f14838d = num2;
        this.f14839e = oVar;
        this.f14840f = origin;
        this.f14841g = z11;
        this.h = oVar != null ? oVar.f14844c : null;
    }

    public static n a(n nVar, Integer num) {
        boolean z10 = nVar.f14835a;
        String str = nVar.f14837c;
        Integer num2 = nVar.f14838d;
        o oVar = nVar.f14839e;
        o.b origin = nVar.f14840f;
        boolean z11 = nVar.f14841g;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new n(z10, num, str, num2, oVar, origin, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f14835a == nVar.f14835a && Intrinsics.a(this.f14836b, nVar.f14836b) && Intrinsics.a(this.f14837c, nVar.f14837c) && Intrinsics.a(this.f14838d, nVar.f14838d) && Intrinsics.a(this.f14839e, nVar.f14839e) && Intrinsics.a(this.f14840f, nVar.f14840f) && this.f14841g == nVar.f14841g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = Boolean.hashCode(this.f14835a) * 31;
        int i10 = 0;
        Integer num = this.f14836b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        String str = this.f14837c;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num2 = this.f14838d;
        if (num2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        o oVar = this.f14839e;
        if (oVar != null) {
            i10 = oVar.hashCode();
        }
        return Boolean.hashCode(this.f14841g) + ((this.f14840f.hashCode() + ((i13 + i10) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ErrorData(hasResolution=");
        sb2.append(this.f14835a);
        sb2.append(", errorMessageRes=");
        sb2.append(this.f14836b);
        sb2.append(", errorCode=");
        sb2.append(this.f14837c);
        sb2.append(", buttonTextRes=");
        sb2.append(this.f14838d);
        sb2.append(", failure=");
        sb2.append(this.f14839e);
        sb2.append(", origin=");
        sb2.append(this.f14840f);
        sb2.append(", userVisibleOrigin=");
        return a0.f.m(sb2, this.f14841g, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ n(boolean z10, Integer num, String str, Integer num2, o oVar, o.b bVar, int i10) {
        this(z10, r4, r5, r6, oVar, r8, r1);
        Integer num3 = (i10 & 2) != 0 ? null : num;
        String str2 = (i10 & 4) != 0 ? null : str;
        Integer num4 = (i10 & 8) != 0 ? null : num2;
        o.b aVar = (i10 & 32) != 0 ? new o.b.a("") : bVar;
        boolean z11 = false;
        if ((i10 & 64) != 0 && num3 != null && num3.intValue() == R.string.text_app_error_occuerred) {
            z11 = true;
        }
    }
}
