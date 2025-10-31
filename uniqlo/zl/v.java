package zl;

import am.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageFilter.kt */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public List<e.f> f38960a;

    /* renamed from: b, reason: collision with root package name */
    public List<e.a> f38961b;

    /* renamed from: c, reason: collision with root package name */
    public List<e.d> f38962c;

    /* renamed from: d, reason: collision with root package name */
    public List<e.b> f38963d;

    /* renamed from: e, reason: collision with root package name */
    public final am.e f38964e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f38965f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f38966g;
    public final Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f38967i;

    /* renamed from: j, reason: collision with root package name */
    public final Boolean f38968j;

    public v(List<e.f> list, List<e.a> list2, List<e.d> list3, List<e.b> list4, am.e eVar, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.f38960a = list;
        this.f38961b = list2;
        this.f38962c = list3;
        this.f38963d = list4;
        this.f38964e = eVar;
        this.f38965f = num;
        this.f38966g = bool;
        this.h = bool2;
        this.f38967i = bool3;
        this.f38968j = bool4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (Intrinsics.a(this.f38960a, vVar.f38960a) && Intrinsics.a(this.f38961b, vVar.f38961b) && Intrinsics.a(this.f38962c, vVar.f38962c) && Intrinsics.a(this.f38963d, vVar.f38963d) && Intrinsics.a(this.f38964e, vVar.f38964e) && Intrinsics.a(this.f38965f, vVar.f38965f) && Intrinsics.a(this.f38966g, vVar.f38966g) && Intrinsics.a(this.h, vVar.h) && Intrinsics.a(this.f38967i, vVar.f38967i) && Intrinsics.a(this.f38968j, vVar.f38968j)) {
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
        int hashCode7;
        int hashCode8;
        int hashCode9;
        List<e.f> list = this.f38960a;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<e.a> list2 = this.f38961b;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<e.d> list3 = this.f38962c;
        if (list3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<e.b> list4 = this.f38963d;
        if (list4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        am.e eVar = this.f38964e;
        if (eVar == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = eVar.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.f38965f;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.f38966g;
        if (bool == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bool.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool2 = this.h;
        if (bool2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool2.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Boolean bool3 = this.f38967i;
        if (bool3 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool3.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Boolean bool4 = this.f38968j;
        if (bool4 != null) {
            i10 = bool4.hashCode();
        }
        return i19 + i10;
    }

    @NotNull
    public final String toString() {
        return "PageFilter(sizes=" + this.f38960a + ", colors=" + this.f38961b + ", prices=" + this.f38962c + ", flags=" + this.f38963d + ", lastAggregations=" + this.f38964e + ", sortOrder=" + this.f38965f + ", isFilterColorReset=" + this.f38966g + ", isFilterSizeReset=" + this.h + ", isFilterPriceReset=" + this.f38967i + ", isFilterFlagReset=" + this.f38968j + ")";
    }

    public v() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
