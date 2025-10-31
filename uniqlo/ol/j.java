package ol;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ol.a;
import zr.k0;

/* compiled from: NewOnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<pl.b, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final j f26663a = new j();

    public j() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(pl.b bVar) {
        String str;
        pl.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        a.C0344a.b[] values = a.C0344a.b.values();
        int a10 = k0.a(values.length);
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        for (a.C0344a.b bVar2 : values) {
            linkedHashMap.put(Integer.valueOf(bVar2.getType()), bVar2);
        }
        a.C0344a.b bVar3 = (a.C0344a.b) linkedHashMap.get(Integer.valueOf(it.f27591a));
        if (bVar3 != null) {
            str = bVar3.getGaLabel();
        } else {
            str = null;
        }
        return String.valueOf(str);
    }
}
