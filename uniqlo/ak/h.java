package ak;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ls.o;
import zr.z;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements o<List<? extends em.a>, Boolean, Integer, Integer, Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f1169b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, d dVar) {
        super(4);
        this.f1168a = str;
        this.f1169b = dVar;
    }

    @Override // ls.o
    public final Integer j(List<? extends em.a> list, Boolean bool, Integer num, Integer num2) {
        Integer num3;
        String str;
        List<? extends em.a> gendersList = list;
        boolean booleanValue = bool.booleanValue();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        Intrinsics.checkNotNullParameter(gendersList, "gendersList");
        em.a aVar = (em.a) z.w(intValue2, gendersList);
        if (aVar != null) {
            num3 = Integer.valueOf(aVar.f13284a);
        } else {
            num3 = null;
        }
        if (booleanValue && (str = this.f1168a) != null) {
            intValue2 = lj.h.a(gendersList, new f(str));
        } else if (booleanValue && num3 != null && num3.intValue() != intValue) {
            this.f1169b.f1148p.B(num3.intValue());
        } else {
            intValue2 = lj.h.a(gendersList, new g(intValue));
        }
        return Integer.valueOf(intValue2);
    }
}
