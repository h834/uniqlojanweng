package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final List<String> f13081a;

    /* renamed from: b, reason: collision with root package name */
    public final List<String> f13082b;

    /* renamed from: c, reason: collision with root package name */
    public final List<String> f13083c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final r f13084d;

    public h1(List<String> list, List<String> list2, List<String> list3, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13081a = list;
        this.f13082b = list2;
        this.f13083c = list3;
        this.f13084d = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        if (Intrinsics.a(this.f13081a, h1Var.f13081a) && Intrinsics.a(this.f13082b, h1Var.f13082b) && Intrinsics.a(this.f13083c, h1Var.f13083c) && Intrinsics.a(this.f13084d, h1Var.f13084d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        List<String> list = this.f13081a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<String> list2 = this.f13082b;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<String> list3 = this.f13083c;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return this.f13084d.hashCode() + ((i12 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ProductIds(default=" + this.f13081a + ", dePrioritized=" + this.f13082b + ", prioritized=" + this.f13083c + ", contentCardER=" + this.f13084d + ")";
    }
}
