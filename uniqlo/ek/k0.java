package ek;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class k0 extends ms.j implements Function0<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f13126a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var) {
        super(0);
        this.f13126a = n0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        o oVar;
        List<o> list = this.f13126a.f13139e;
        if (list != null && (oVar = (o) zr.z.v(list)) != null) {
            z10 = oVar instanceof j0;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
