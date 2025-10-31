package tm;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: StoreListProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f31771a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f31772b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f31773c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31774d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31775e;

    /* renamed from: f, reason: collision with root package name */
    public final List<b> f31776f;

    /* renamed from: g, reason: collision with root package name */
    public final List<d0> f31777g;
    public final List<w0> h;

    /* renamed from: i, reason: collision with root package name */
    public final List<s0> f31778i;

    public a(String str, @NotNull LinkedHashMap mainImages, @NotNull LinkedHashMap chipImages, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        Intrinsics.checkNotNullParameter(mainImages, "mainImages");
        Intrinsics.checkNotNullParameter(chipImages, "chipImages");
        this.f31771a = str;
        this.f31772b = mainImages;
        this.f31773c = chipImages;
        this.f31774d = str2;
        this.f31775e = str3;
        this.f31776f = arrayList;
        this.f31777g = arrayList2;
        this.h = arrayList3;
        this.f31778i = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f31771a, aVar.f31771a) && Intrinsics.a(this.f31772b, aVar.f31772b) && Intrinsics.a(this.f31773c, aVar.f31773c) && Intrinsics.a(this.f31774d, aVar.f31774d) && Intrinsics.a(this.f31775e, aVar.f31775e) && Intrinsics.a(this.f31776f, aVar.f31776f) && Intrinsics.a(this.f31777g, aVar.f31777g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f31778i, aVar.f31778i)) {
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
        int i10 = 0;
        String str = this.f31771a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode7 = (this.f31773c.hashCode() + ((this.f31772b.hashCode() + (hashCode * 31)) * 31)) * 31;
        String str2 = this.f31774d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (hashCode7 + hashCode2) * 31;
        String str3 = this.f31775e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        List<b> list = this.f31776f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        List<d0> list2 = this.f31777g;
        if (list2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list2.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        List<w0> list3 = this.h;
        if (list3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list3.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        List<s0> list4 = this.f31778i;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreListProductBusinessModel(l1Id=");
        sb2.append(this.f31771a);
        sb2.append(", mainImages=");
        sb2.append(this.f31772b);
        sb2.append(", chipImages=");
        sb2.append(this.f31773c);
        sb2.append(", genderName=");
        sb2.append(this.f31774d);
        sb2.append(", productId=");
        sb2.append(this.f31775e);
        sb2.append(", skus=");
        sb2.append(this.f31776f);
        sb2.append(", colors=");
        sb2.append(this.f31777g);
        sb2.append(", sizes=");
        sb2.append(this.h);
        sb2.append(", plds=");
        return androidx.activity.b.i(sb2, this.f31778i, ")");
    }
}
