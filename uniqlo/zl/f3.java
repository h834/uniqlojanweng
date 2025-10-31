package zl;

import am.e;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSearchFilterManager.kt */
/* loaded from: classes2.dex */
public final class f3 {

    /* renamed from: b, reason: collision with root package name */
    public static Integer f38605b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f38606c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f38607d = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f38608a;

    public f3() {
        tr.a<Integer> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38608a = D;
    }

    public static void b(int i10, Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            LinkedHashMap linkedHashMap = f38606c;
            v vVar = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar == null) {
                vVar = new v();
            }
            vVar.f38965f = Integer.valueOf(i10);
            LinkedHashMap linkedHashMap2 = f38607d;
            Collection collection = (List) linkedHashMap2.get(Integer.valueOf(intValue));
            if (collection == null) {
                collection = zr.b0.f39229a;
            }
            Integer valueOf = Integer.valueOf(intValue);
            if (valueOf != null) {
                int intValue2 = valueOf.intValue();
                linkedHashMap.put(Integer.valueOf(intValue2), vVar);
                linkedHashMap2.put(Integer.valueOf(intValue2), collection);
            }
        }
    }

    public final void a(Integer num, Integer num2, @NotNull List<e.f> sizes, @NotNull List<e.a> colors, @NotNull List<e.d> prices, @NotNull List<e.b> flags, @NotNull List<e.a> allColorList, am.e eVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        Integer num3;
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(allColorList, "allColorList");
        if (num2 != null) {
            int intValue = num2.intValue();
            f38605b = Integer.valueOf(intValue);
            this.f38608a.c(Integer.valueOf(intValue));
        }
        LinkedHashMap linkedHashMap = f38606c;
        v vVar = (v) linkedHashMap.get(num);
        if (vVar != null) {
            num3 = vVar.f38965f;
        } else {
            num3 = null;
        }
        v vVar2 = new v(sizes, colors, prices, flags, eVar, num3, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13));
        if (num != null) {
            int intValue2 = num.intValue();
            linkedHashMap.put(Integer.valueOf(intValue2), vVar2);
            f38607d.put(Integer.valueOf(intValue2), allColorList);
        }
    }
}
