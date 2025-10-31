package r9;

import android.util.SparseArray;
import androidx.viewpager.widget.ViewPager;
import g9.h;
import i9.a2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOnboardingFragment.kt */
/* loaded from: classes.dex */
public final class g extends ViewPager.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f29525a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ms.y<c> f29526b;

    public g(f fVar, ms.y<c> yVar) {
        this.f29525a = fVar;
        this.f29526b = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.i
    public final void a(int i10) {
        T t7;
        List list;
        WeakReference<c> weakReference;
        f fVar = this.f29525a;
        i v02 = fVar.v0();
        if (v02.f29534t != i10) {
            v02.u = false;
            v02.f29535v = true;
        }
        v02.f29534t = i10;
        e eVar = fVar.f29519l0;
        if (eVar != null) {
            SparseArray<WeakReference<c>> sparseArray = eVar.f29512l;
            if (sparseArray.size() > i10 && (weakReference = sparseArray.get(i10)) != null) {
                t7 = weakReference.get();
            } else {
                t7 = 0;
            }
            this.f29526b.f23716a = t7;
            b.Companion.getClass();
            list = b.allOnboardings;
            if (i10 == list.size() - 1) {
                g9.h hVar = fVar.g0;
                if (hVar != null) {
                    h.a aVar = hVar.f14694b;
                    if (aVar != null) {
                        aVar.e();
                        return;
                    }
                    return;
                }
                Intrinsics.k("paymentHelper");
                throw null;
            }
            return;
        }
        Intrinsics.k("pagerAdapter");
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
    public final void k(int i10) {
        ms.y<c> yVar = this.f29526b;
        f fVar = this.f29525a;
        if (i10 != 0) {
            if (i10 == 1 && fVar.v0().u) {
                c cVar = yVar.f23716a;
                if (cVar != null) {
                    a2 a2Var = cVar.f29497i0;
                    if (a2Var != null) {
                        a2Var.C.f();
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                fVar.v0().u = false;
                return;
            }
            return;
        }
        if (fVar.v0().f29535v) {
            c cVar2 = yVar.f23716a;
            if (cVar2 != null) {
                cVar2.u0();
            }
            fVar.v0().f29535v = false;
        }
    }
}
