package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f31075a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31076b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31077c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31078d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31079e;

    public s0(Boolean bool, String str, String str2, String str3, String str4) {
        this.f31075a = bool;
        this.f31076b = str;
        this.f31077c = str2;
        this.f31078d = str3;
        this.f31079e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (Intrinsics.a(this.f31075a, s0Var.f31075a) && Intrinsics.a(this.f31076b, s0Var.f31076b) && Intrinsics.a(this.f31077c, s0Var.f31077c) && Intrinsics.a(this.f31078d, s0Var.f31078d) && Intrinsics.a(this.f31079e, s0Var.f31079e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        Boolean bool = this.f31075a;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f31076b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f31077c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f31078d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f31079e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MediaBannerFloatingTicker(enableClose=");
        sb2.append(this.f31075a);
        sb2.append(", message=");
        sb2.append(this.f31076b);
        sb2.append(", linkUrl=");
        sb2.append(this.f31077c);
        sb2.append(", analyticsEventCategory=");
        sb2.append(this.f31078d);
        sb2.append(", analyticsEventLabel=");
        return a0.a.n(sb2, this.f31079e, ")");
    }
}
