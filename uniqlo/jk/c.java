package jk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponList.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a.b> f20336a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<a.b> f20337b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<a.b> f20338c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20339d;

    /* compiled from: CouponList.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static c a(@NotNull List allItems, boolean z10) {
            Intrinsics.checkNotNullParameter(allItems, "allItems");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = allItems.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                a.b bVar = (a.b) it.next();
                boolean contains = bVar.f21425i.contains(a.EnumC0273a.EC);
                boolean contains2 = bVar.f21425i.contains(a.EnumC0273a.STORE);
                if (contains && contains2) {
                    arrayList.add(bVar);
                } else if (contains) {
                    arrayList3.add(bVar);
                } else if (contains2) {
                    arrayList2.add(bVar);
                }
                if (bVar.b() && z10) {
                    z11 = true;
                }
            }
            return new c(arrayList, arrayList2, arrayList3, z11);
        }
    }

    /* compiled from: CouponList.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20340a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.EC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20340a = iArr;
        }
    }

    public c(@NotNull ArrayList storeAndOnlineCoupons, @NotNull ArrayList storeCoupons, @NotNull ArrayList onlineCoupons, boolean z10) {
        Intrinsics.checkNotNullParameter(storeAndOnlineCoupons, "storeAndOnlineCoupons");
        Intrinsics.checkNotNullParameter(storeCoupons, "storeCoupons");
        Intrinsics.checkNotNullParameter(onlineCoupons, "onlineCoupons");
        this.f20336a = storeAndOnlineCoupons;
        this.f20337b = storeCoupons;
        this.f20338c = onlineCoupons;
        this.f20339d = z10;
    }

    public final int a(@NotNull a.b item) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(item, "item");
        List<a.b> list = this.f20336a;
        if (list.isEmpty()) {
            size = 2;
        } else {
            size = list.size() + 1;
        }
        List<a.b> list2 = this.f20337b;
        if (list2.isEmpty()) {
            size2 = size + 1;
        } else {
            size2 = list2.size() + size;
        }
        int i10 = size2 + 1;
        if (list.contains(item)) {
            return list.indexOf(item) + 1;
        }
        if (list2.contains(item)) {
            return list2.indexOf(item) + size + 1;
        }
        return this.f20338c.indexOf(item) + i10 + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f20336a, cVar.f20336a) && Intrinsics.a(this.f20337b, cVar.f20337b) && Intrinsics.a(this.f20338c, cVar.f20338c) && this.f20339d == cVar.f20339d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20339d) + a2.p.c(this.f20338c, a2.p.c(this.f20337b, this.f20336a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "CouponList(storeAndOnlineCoupons=" + this.f20336a + ", storeCoupons=" + this.f20337b + ", onlineCoupons=" + this.f20338c + ", shouldAlertExpirationDate=" + this.f20339d + ")";
    }
}
