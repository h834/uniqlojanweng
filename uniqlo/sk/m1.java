package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class m1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final String f31015a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31016b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31017c;

    public m1() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (Intrinsics.a(this.f31015a, m1Var.f31015a) && Intrinsics.a(this.f31016b, m1Var.f31016b) && Intrinsics.a(this.f31017c, m1Var.f31017c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f31015a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f31016b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return this.f31017c.hashCode() + ((i11 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersonalizedStoreData(selectedStoreName=");
        sb2.append(this.f31015a);
        sb2.append(", selectedStoreId=");
        sb2.append(this.f31016b);
        sb2.append(", gaCategory=");
        return a0.a.n(sb2, this.f31017c, ")");
    }

    public m1(String str, String str2, @NotNull String gaCategory) {
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        this.f31015a = str;
        this.f31016b = str2;
        this.f31017c = gaCategory;
    }

    public /* synthetic */ m1(String str, int i10) {
        this(null, null, (i10 & 4) != 0 ? "" : str);
    }
}
