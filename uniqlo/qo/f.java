package qo;

import android.graphics.Typeface;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<em.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28657a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar) {
        super(1);
        this.f28657a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.b bVar) {
        em.b bVar2 = bVar;
        vt.a.f33658a.f("Close " + bVar2, new Object[0]);
        a aVar = this.f28657a;
        Iterator it = a.A0(aVar).iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            a.B0(aVar, u0Var.f28763f, u0Var.y());
            if (bVar2 == u0Var.f28763f) {
                u0Var.y().F.setTypeface(Typeface.DEFAULT);
                u0Var.y().C.setImageResource(R.drawable.ic_accordion_expand_24);
            }
        }
        return Unit.f21786a;
    }
}
