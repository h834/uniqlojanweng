package am;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f1258a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f1259b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1260c;

    /* renamed from: d, reason: collision with root package name */
    public final e f1261d;

    /* renamed from: e, reason: collision with root package name */
    public final List<String> f1262e;

    /* renamed from: f, reason: collision with root package name */
    public final List<h> f1263f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1264g;

    @NotNull
    public final List<c> h;

    public /* synthetic */ f(ArrayList arrayList, Integer num, String str, e eVar, List list, List list2, int i10) {
        this((List<c>) arrayList, num, (i10 & 4) != 0 ? null : str, eVar, (List<String>) ((i10 & 16) != 0 ? null : list), (List<h>) ((i10 & 32) != 0 ? null : list2), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f a(f fVar, ArrayList arrayList, e eVar, boolean z10, int i10) {
        Integer num;
        String str;
        List<String> list;
        List<h> list2;
        List list3 = arrayList;
        if ((i10 & 1) != 0) {
            list3 = fVar.f1258a;
        }
        List unfilteredItems = list3;
        if ((i10 & 2) != 0) {
            num = fVar.f1259b;
        } else {
            num = null;
        }
        if ((i10 & 4) != 0) {
            str = fVar.f1260c;
        } else {
            str = null;
        }
        if ((i10 & 8) != 0) {
            eVar = fVar.f1261d;
        }
        e eVar2 = eVar;
        if ((i10 & 16) != 0) {
            list = fVar.f1262e;
        } else {
            list = null;
        }
        if ((i10 & 32) != 0) {
            list2 = fVar.f1263f;
        } else {
            list2 = null;
        }
        if ((i10 & 64) != 0) {
            z10 = fVar.f1264g;
        }
        fVar.getClass();
        Intrinsics.checkNotNullParameter(unfilteredItems, "unfilteredItems");
        return new f((List<c>) unfilteredItems, num, str, eVar2, list, list2, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r3 != false) goto L19;
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList b() {
        boolean z10;
        boolean z11;
        List<c> list = this.h;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            c cVar = (c) obj;
            String str = cVar.f1209a;
            boolean z12 = true;
            if (str != null && str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (cVar.f1212d != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            z12 = false;
            if (z12) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((c) next).f1214f)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f1258a, fVar.f1258a) && Intrinsics.a(this.f1259b, fVar.f1259b) && Intrinsics.a(this.f1260c, fVar.f1260c) && Intrinsics.a(this.f1261d, fVar.f1261d) && Intrinsics.a(this.f1262e, fVar.f1262e) && Intrinsics.a(this.f1263f, fVar.f1263f) && this.f1264g == fVar.f1264g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = this.f1258a.hashCode() * 31;
        int i10 = 0;
        Integer num = this.f1259b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode5 + hashCode) * 31;
        String str = this.f1260c;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        e eVar = this.f1261d;
        if (eVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = eVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<String> list = this.f1262e;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<h> list2 = this.f1263f;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return Boolean.hashCode(this.f1264g) + ((i14 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductListBusinessModel(unfilteredItems=");
        sb2.append(this.f1258a);
        sb2.append(", totalCount=");
        sb2.append(this.f1259b);
        sb2.append(", title=");
        sb2.append(this.f1260c);
        sb2.append(", aggregations=");
        sb2.append(this.f1261d);
        sb2.append(", relaxedQueries=");
        sb2.append(this.f1262e);
        sb2.append(", relaxedQueryItems=");
        sb2.append(this.f1263f);
        sb2.append(", isLastResponseEmpty=");
        return a0.f.m(sb2, this.f1264g, ")");
    }

    public f(@NotNull List<c> unfilteredItems, Integer num, String str, e eVar, List<String> list, List<h> list2, boolean z10) {
        Intrinsics.checkNotNullParameter(unfilteredItems, "unfilteredItems");
        this.f1258a = unfilteredItems;
        this.f1259b = num;
        this.f1260c = str;
        this.f1261d = eVar;
        this.f1262e = list;
        this.f1263f = list2;
        this.f1264g = z10;
        this.h = unfilteredItems;
    }
}
