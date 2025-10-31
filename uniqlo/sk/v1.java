package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v1 extends m {

    /* renamed from: c, reason: collision with root package name */
    public final m.a f31104c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31105d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31106e;

    /* renamed from: f, reason: collision with root package name */
    public final List<String> f31107f;

    /* renamed from: i, reason: collision with root package name */
    public final List<String> f31108i;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f31109p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f31110q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f31111r;

    /* renamed from: s, reason: collision with root package name */
    public final String f31112s;

    /* renamed from: t, reason: collision with root package name */
    public final String f31113t;

    public v1() {
        super(null);
        this.f31104c = null;
        this.f31105d = null;
        this.f31106e = null;
        this.f31107f = null;
        this.f31108i = null;
        this.f31109p = null;
        this.f31110q = null;
        this.f31111r = null;
        this.f31112s = null;
        this.f31113t = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        if (Intrinsics.a(this.f31104c, v1Var.f31104c) && Intrinsics.a(this.f31105d, v1Var.f31105d) && Intrinsics.a(this.f31106e, v1Var.f31106e) && Intrinsics.a(this.f31107f, v1Var.f31107f) && Intrinsics.a(this.f31108i, v1Var.f31108i) && Intrinsics.a(this.f31109p, v1Var.f31109p) && Intrinsics.a(this.f31110q, v1Var.f31110q) && Intrinsics.a(this.f31111r, v1Var.f31111r)) {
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
        int hashCode6;
        int hashCode7;
        int i10 = 0;
        m.a aVar = this.f31104c;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f31105d;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f31106e;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<String> list = this.f31107f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<String> list2 = this.f31108i;
        if (list2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.f31109p;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num2 = this.f31110q;
        if (num2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num3 = this.f31111r;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return i17 + i10;
    }

    @NotNull
    public final String toString() {
        return "SearchDestination(dest=" + this.f31104c + ", query=" + this.f31105d + ", path=" + this.f31106e + ", colorCodes=" + this.f31107f + ", sizeCodes=" + this.f31108i + ", sort=" + this.f31109p + ", offset=" + this.f31110q + ", limit=" + this.f31111r + ")";
    }
}
