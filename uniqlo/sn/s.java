package sn;

import androidx.viewpager2.widget.ViewPager2;
import ij.wp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import sk.z0;

/* compiled from: VerticalScollView.kt */
/* loaded from: classes2.dex */
public final class s extends ViewPager2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f31293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wp f31294b;

    public s(q qVar, wp wpVar) {
        this.f31293a = qVar;
        this.f31294b = wpVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void a(int i10) {
        q qVar = this.f31293a;
        if (qVar.f31270e.f31145a.size() > 1 && i10 == 0) {
            wp wpVar = this.f31294b;
            int currentItem = wpVar.F.getCurrentItem();
            z0 z0Var = qVar.f31270e;
            int size = z0Var.f31145a.size() + 1;
            ViewPager2 viewPager2 = wpVar.F;
            if (currentItem == size) {
                viewPager2.c(1, false);
            } else if (currentItem == 0) {
                viewPager2.c(z0Var.f31145a.size(), false);
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void c(int i10) {
        q qVar = this.f31293a;
        try {
            q.f31269p.put(Integer.valueOf(qVar.f31270e.f31146b), Integer.valueOf(i10));
            qVar.B();
            if (qVar.z() && qVar.f31272g.f29834d0) {
                Function0<Unit> function0 = qVar.f31276l;
                if (function0 == null) {
                    qVar.A();
                } else {
                    function0.invoke();
                }
            }
        } catch (Exception e10) {
            te.c.a().c(e10);
        }
    }
}
