package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class t extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final String f31080a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31081b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31082c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31083d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31084e;

    public t(String str, String str2, String str3, String str4, String str5) {
        this.f31080a = str;
        this.f31081b = str2;
        this.f31082c = str3;
        this.f31083d = str4;
        this.f31084e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (Intrinsics.a(this.f31080a, tVar.f31080a) && Intrinsics.a(this.f31081b, tVar.f31081b) && Intrinsics.a(this.f31082c, tVar.f31082c) && Intrinsics.a(this.f31083d, tVar.f31083d) && Intrinsics.a(this.f31084e, tVar.f31084e)) {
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
        String str = this.f31080a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f31081b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f31082c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f31083d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f31084e;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GenderER(label=");
        sb2.append(this.f31080a);
        sb2.append(", url=");
        sb2.append(this.f31081b);
        sb2.append(", target=");
        sb2.append(this.f31082c);
        sb2.append(", gaCategory=");
        sb2.append(this.f31083d);
        sb2.append(", gaLabel=");
        return a0.a.n(sb2, this.f31084e, ")");
    }
}
