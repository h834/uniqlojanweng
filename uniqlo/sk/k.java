package sk;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f30997a;

    /* renamed from: b, reason: collision with root package name */
    public final Pair<Integer, Integer> f30998b;

    public k(String str, Pair<Integer, Integer> pair) {
        this.f30997a = str;
        this.f30998b = pair;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f30997a, kVar.f30997a) && Intrinsics.a(this.f30998b, kVar.f30998b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f30997a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Pair<Integer, Integer> pair = this.f30998b;
        if (pair != null) {
            i10 = pair.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "CmsBannerData(imageUrl=" + this.f30997a + ", imageRatio=" + this.f30998b + ")";
    }
}
