package xl;

import com.fastretailing.data.product.entity.ProductFlags;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f35882a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35883b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35884c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35885d;

    /* renamed from: e, reason: collision with root package name */
    public final int f35886e;

    /* renamed from: f, reason: collision with root package name */
    public final String f35887f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f35888g;
    public final ProductFlags.NameWording h;

    public /* synthetic */ g0(int i10, String str, String str2, String str3, int i11, String str4, boolean z10, int i12) {
        this(i10, str, str2, (i12 & 8) != 0 ? "" : str3, i11, (i12 & 32) != 0 ? "" : str4, (i12 & 64) != 0 ? true : z10, (ProductFlags.NameWording) null);
    }

    public final boolean a() {
        String str = this.f35885d;
        if (kotlin.text.n.j(str, "price", true) || kotlin.text.n.j(str, "price_flag", true)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.f35882a == g0Var.f35882a && Intrinsics.a(this.f35883b, g0Var.f35883b) && Intrinsics.a(this.f35884c, g0Var.f35884c) && Intrinsics.a(this.f35885d, g0Var.f35885d) && this.f35886e == g0Var.f35886e && Intrinsics.a(this.f35887f, g0Var.f35887f) && this.f35888g == g0Var.f35888g && Intrinsics.a(this.h, g0Var.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = Integer.hashCode(this.f35882a) * 31;
        int i10 = 0;
        String str = this.f35883b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode5 + hashCode) * 31;
        String str2 = this.f35884c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35885d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int c10 = ag.x.c(this.f35886e, (i12 + hashCode3) * 31, 31);
        String str4 = this.f35887f;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int d5 = a0.f.d(this.f35888g, (c10 + hashCode4) * 31, 31);
        ProductFlags.NameWording nameWording = this.h;
        if (nameWording != null) {
            i10 = nameWording.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductFlag(id=" + this.f35882a + ", code=" + this.f35883b + ", name=" + this.f35884c + ", type=" + this.f35885d + ", flagColor=" + this.f35886e + ", description=" + this.f35887f + ", representative=" + this.f35888g + ", nameWording=" + this.h + ")";
    }

    public g0(int i10, String str, String str2, String str3, int i11, String str4, boolean z10, ProductFlags.NameWording nameWording) {
        this.f35882a = i10;
        this.f35883b = str;
        this.f35884c = str2;
        this.f35885d = str3;
        this.f35886e = i11;
        this.f35887f = str4;
        this.f35888g = z10;
        this.h = nameWording;
    }
}
