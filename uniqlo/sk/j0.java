package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30968a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30969b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30970c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30971d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30972e;

    /* renamed from: f, reason: collision with root package name */
    public final String f30973f;

    public j0(@NotNull String title, String str, String str2, String str3, String str4, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f30968a = title;
        this.f30969b = z10;
        this.f30970c = str;
        this.f30971d = str2;
        this.f30972e = str3;
        this.f30973f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (Intrinsics.a(this.f30968a, j0Var.f30968a) && this.f30969b == j0Var.f30969b && Intrinsics.a(this.f30970c, j0Var.f30970c) && Intrinsics.a(this.f30971d, j0Var.f30971d) && Intrinsics.a(this.f30972e, j0Var.f30972e) && Intrinsics.a(this.f30973f, j0Var.f30973f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int d5 = a0.f.d(this.f30969b, this.f30968a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f30970c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f30971d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f30972e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f30973f;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LinkTextData(title=");
        sb2.append(this.f30968a);
        sb2.append(", uppercase=");
        sb2.append(this.f30969b);
        sb2.append(", alignment=");
        sb2.append(this.f30970c);
        sb2.append(", type=");
        sb2.append(this.f30971d);
        sb2.append(", iconName=");
        sb2.append(this.f30972e);
        sb2.append(", iconPosition=");
        return a0.a.n(sb2, this.f30973f, ")");
    }
}
