package bp;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.e1;

/* compiled from: StyleBookListFragment.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<xl.k, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f6881a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<String> f6882b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6883c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, ArrayList arrayList, int i10) {
        super(1);
        this.f6881a = bVar;
        this.f6882b = arrayList;
        this.f6883c = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.k kVar) {
        String str;
        xl.k kVar2 = kVar;
        b bVar = this.f6881a;
        fn.a aVar = bVar.f6870f0;
        if (aVar != null) {
            e1 e1Var = e1.BOOK;
            List<String> list = this.f6882b;
            int i10 = this.f6883c;
            aVar.Q(list, e1Var, i10);
            String substring = bVar.s0().substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            hj.a aVar2 = bVar.f6871h0;
            if (aVar2 != null) {
                String str2 = list.get(i10);
                Bundle bundle = bVar.f3302i;
                if (bundle != null) {
                    str = bundle.getString("l2Id");
                } else {
                    str = null;
                }
                hj.a.b(aVar2, "Styling", "Click_Styling", "StylingBook", 0L, str, null, null, null, null, null, str2, null, null, null, 126904);
                hj.j jVar = bVar.f6872i0;
                if (jVar != null) {
                    hj.j.t(jVar, "styling", "click_styling", kVar2.f35958a, null, null, substring, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                    return Unit.f21786a;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
        Intrinsics.k("navigator");
        throw null;
    }
}
