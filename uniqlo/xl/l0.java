package xl;

import com.fastretailing.data.product.entity.Model;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final l0 f35965l = new l0("no image", "", null, null, "", null, true);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35966a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35967b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35968c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35969d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35970e;

    /* renamed from: f, reason: collision with root package name */
    public final List<Model> f35971f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f35972g;

    @NotNull
    public final yr.d h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final yr.d f35973i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final yr.d f35974j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final yr.d f35975k;

    public l0(@NotNull String str, @NotNull String str2, String str3, String str4, @NotNull String str5, List list, boolean z10) {
        ag.x.l(str, "imageUrl", str2, "videoUrl", str5, "imageText");
        this.f35966a = str;
        this.f35967b = str2;
        this.f35968c = str3;
        this.f35969d = str4;
        this.f35970e = z10;
        this.f35971f = list;
        this.f35972g = str5;
        this.h = yr.e.a(new h0(this));
        this.f35973i = yr.e.a(new k0(this));
        this.f35974j = yr.e.a(new i0(this));
        this.f35975k = yr.e.a(new j0(this));
    }

    public final boolean a() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.f35973i.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        if (Intrinsics.a(this.f35966a, l0Var.f35966a) && Intrinsics.a(this.f35967b, l0Var.f35967b) && Intrinsics.a(this.f35968c, l0Var.f35968c) && Intrinsics.a(this.f35969d, l0Var.f35969d) && this.f35970e == l0Var.f35970e && Intrinsics.a(this.f35971f, l0Var.f35971f) && Intrinsics.a(this.f35972g, l0Var.f35972g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int d5 = a0.a.d(this.f35967b, this.f35966a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f35968c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f35969d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d10 = a0.f.d(this.f35970e, (i11 + hashCode2) * 31, 31);
        List<Model> list = this.f35971f;
        if (list != null) {
            i10 = list.hashCode();
        }
        return this.f35972g.hashCode() + ((d10 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductImage(imageUrl=");
        sb2.append(this.f35966a);
        sb2.append(", videoUrl=");
        sb2.append(this.f35967b);
        sb2.append(", modelSize=");
        sb2.append(this.f35968c);
        sb2.append(", productSize=");
        sb2.append(this.f35969d);
        sb2.append(", isMain=");
        sb2.append(this.f35970e);
        sb2.append(", model=");
        sb2.append(this.f35971f);
        sb2.append(", imageText=");
        return a0.a.n(sb2, this.f35972g, ")");
    }
}
