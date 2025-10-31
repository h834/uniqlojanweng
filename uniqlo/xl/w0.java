package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36160a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36161b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36162c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f36163d;

    public w0(String str, String str2, String str3, Boolean bool) {
        this.f36160a = str;
        this.f36161b = str2;
        this.f36162c = str3;
        this.f36163d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (Intrinsics.a(this.f36160a, w0Var.f36160a) && Intrinsics.a(this.f36161b, w0Var.f36161b) && Intrinsics.a(this.f36162c, w0Var.f36162c) && Intrinsics.a(this.f36163d, w0Var.f36163d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f36160a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36161b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f36162c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool = this.f36163d;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductSize(code=" + this.f36160a + ", displayCode=" + this.f36161b + ", name=" + this.f36162c + ", hidden=" + this.f36163d + ")";
    }
}
