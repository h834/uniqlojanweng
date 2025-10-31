package qo;

import android.graphics.Typeface;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<em.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28651a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar) {
        super(1);
        this.f28651a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.b bVar) {
        em.b bVar2 = bVar;
        vt.a.f33658a.f("Open " + bVar2, new Object[0]);
        a aVar = this.f28651a;
        Iterator it = a.A0(aVar).iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            if (bVar2 == u0Var.f28763f) {
                u0Var.y().F.setTypeface(Typeface.DEFAULT_BOLD);
                u0Var.y().C.setImageResource(R.drawable.ic_accordion_collapse_24);
            }
            em.b bVar3 = u0Var.f28763f;
            if (bVar2 != bVar3) {
                a.B0(aVar, bVar3, u0Var.y());
                u0Var.f28762e.z().D.b(false);
            }
        }
        return Unit.f21786a;
    }
}
