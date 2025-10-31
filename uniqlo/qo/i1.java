package qo;

import com.uniqlo.sg.catalogue.R;
import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class i1 extends ms.j implements Function1<gk.n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final i1 f28696a = new i1();

    public i1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.n nVar) {
        Integer num;
        gk.n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.h == o.a.OFFLINE) {
            num = Integer.valueOf(R.string.text_no_internet_connection);
        } else {
            num = it.f14836b;
        }
        gk.n.a(it, num);
        return Unit.f21786a;
    }
}
