package ol;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ol.a;
import zr.k0;

/* compiled from: NewOnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<pl.a, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final i f26662a = new i();

    public i() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(pl.a aVar) {
        String str;
        pl.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        a.C0344a.EnumC0345a[] values = a.C0344a.EnumC0345a.values();
        int a10 = k0.a(values.length);
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        for (a.C0344a.EnumC0345a enumC0345a : values) {
            linkedHashMap.put(Integer.valueOf(enumC0345a.getType()), enumC0345a);
        }
        a.C0344a.EnumC0345a enumC0345a2 = (a.C0344a.EnumC0345a) linkedHashMap.get(Integer.valueOf(it.f27588a));
        if (enumC0345a2 != null) {
            str = enumC0345a2.getGaLabel();
        } else {
            str = null;
        }
        return String.valueOf(str);
    }
}
