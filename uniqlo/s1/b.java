package s1;

import ac.g;
import af.f0;
import ag.x;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.e;
import androidx.fragment.app.strictmode.Violation;
import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import ba.h;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.util.k;
import ea.u;
import h1.o;
import h2.a1;
import h2.b1;
import h2.d0;
import h2.d1;
import h2.i0;
import ij.io;
import ij.ws;
import ij.ys;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import ko.j;
import kotlin.jvm.internal.Intrinsics;
import mk.v;
import mo.b0;
import po.p;
import re.n;
import wl.i1;
import xe.q;
import xe.w;
import yg.m;
import ze.d;
import ze.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30278b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30279c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f30277a = i10;
        this.f30278b = obj;
        this.f30279c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        throw null;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z13 = true;
        switch (this.f30277a) {
            case 0:
                String str = (String) this.f30278b;
                Violation violation = (Violation) this.f30279c;
                Intrinsics.checkNotNullParameter(violation, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
                throw violation;
            case 1:
                d0 d0Var = (d0) this.f30278b;
                i0.d dVar = (i0.d) this.f30279c;
                int i12 = d0Var.H - dVar.f15312c;
                d0Var.H = i12;
                if (dVar.f15313d) {
                    d0Var.I = dVar.f15314e;
                    d0Var.J = true;
                }
                if (dVar.f15315f) {
                    d0Var.K = dVar.f15316g;
                }
                if (i12 == 0) {
                    t tVar = dVar.f15311b.f15144a;
                    if (!d0Var.f15197i0.f15144a.p() && tVar.p()) {
                        d0Var.f15199j0 = -1;
                        d0Var.f15201k0 = 0L;
                    }
                    if (!tVar.p()) {
                        List asList = Arrays.asList(((d1) tVar).f15227r);
                        if (asList.size() == d0Var.f15205o.size()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        g.i(z11);
                        for (int i13 = 0; i13 < asList.size(); i13++) {
                            ((d0.d) d0Var.f15205o.get(i13)).f15222b = (t) asList.get(i13);
                        }
                    }
                    long j10 = -9223372036854775807L;
                    if (d0Var.J) {
                        if (dVar.f15311b.f15145b.equals(d0Var.f15197i0.f15145b) && dVar.f15311b.f15147d == d0Var.f15197i0.f15160r) {
                            z13 = false;
                        }
                        if (z13) {
                            if (!tVar.p() && !dVar.f15311b.f15145b.a()) {
                                b1 b1Var = dVar.f15311b;
                                i.b bVar = b1Var.f15145b;
                                long j11 = b1Var.f15147d;
                                Object obj = bVar.f156a;
                                t.b bVar2 = d0Var.f15204n;
                                tVar.g(obj, bVar2);
                                j10 = j11 + bVar2.f4217e;
                            } else {
                                j10 = dVar.f15311b.f15147d;
                            }
                        }
                        z10 = z13;
                    } else {
                        z10 = false;
                    }
                    d0Var.J = false;
                    d0Var.z0(dVar.f15311b, 1, d0Var.K, false, z10, d0Var.I, j10, -1, false);
                    return;
                }
                return;
            case 2:
                a1.a aVar = (a1.a) this.f30278b;
                Pair pair = (Pair) this.f30279c;
                a1.this.h.h0(((Integer) pair.first).intValue(), (i.b) pair.second);
                return;
            case 3:
            case 9:
            default:
                p this$0 = (p) this.f30278b;
                TextView textView = (TextView) this.f30279c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                io ioVar = this$0.f27825w0;
                if (ioVar != null) {
                    ioVar.M.getLocationOnScreen(iArr);
                    textView.getLocationOnScreen(iArr2);
                    int height = (textView.getHeight() + iArr2[1]) - iArr[1];
                    io ioVar2 = this$0.f27825w0;
                    if (ioVar2 != null) {
                        ViewGroup.LayoutParams layoutParams = ioVar2.N.getLayoutParams();
                        Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.topMargin = height;
                        io ioVar3 = this$0.f27825w0;
                        if (ioVar3 != null) {
                            ioVar3.N.setLayoutParams(marginLayoutParams);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            case 4:
                Runnable command = (Runnable) this.f30278b;
                x.k(this.f30279c);
                Intrinsics.checkNotNullParameter(command, "$command");
                Intrinsics.checkNotNullParameter(null, "this$0");
                command.run();
                throw null;
            case 5:
                n nVar = (n) this.f30278b;
                fg.b bVar3 = (fg.b) this.f30279c;
                synchronized (nVar) {
                    if (nVar.f29655b == null) {
                        nVar.f29654a.add(bVar3);
                    } else {
                        nVar.f29655b.add(bVar3.get());
                    }
                }
                return;
            case 6:
                ((q) this.f30279c).c((String) this.f30278b, Boolean.FALSE);
                return;
            case 7:
                w wVar = (w) this.f30279c;
                String str2 = (String) this.f30278b;
                l lVar = wVar.f35645g.f35612d;
                lVar.getClass();
                String a10 = d.a(1024, str2);
                synchronized (lVar.f38362g) {
                    String reference = lVar.f38362g.getReference();
                    if (a10 == null) {
                        if (reference == null) {
                            z12 = true;
                        }
                    } else {
                        z12 = a10.equals(reference);
                    }
                    if (!z12) {
                        lVar.f38362g.set(a10, true);
                        lVar.f38357b.f37514b.a(new e(lVar, 16));
                        return;
                    }
                    return;
                }
            case 8:
                ef.c cVar = (ef.c) this.f30278b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f30279c;
                cVar.getClass();
                try {
                    h<f0> hVar = cVar.h;
                    ba.e eVar = ba.e.HIGHEST;
                    if (hVar instanceof u) {
                        ea.w.a().f12699d.a(((u) hVar).f12690a.e(eVar), 1);
                    } else {
                        String c10 = ia.a.c("ForcedSender");
                        if (Log.isLoggable(c10, 5)) {
                            Log.w(c10, String.format("Expected instance of `TransportImpl`, got `%s`.", hVar));
                        }
                    }
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 10:
                AppStartTrace appStartTrace = (AppStartTrace) this.f30278b;
                m.b bVar4 = (m.b) this.f30279c;
                k kVar = AppStartTrace.E;
                appStartTrace.getClass();
                appStartTrace.f10071b.c(bVar4.q(), yg.d.FOREGROUND_BACKGROUND);
                return;
            case 11:
                wg.a aVar2 = (wg.a) this.f30278b;
                k kVar2 = (k) this.f30279c;
                rg.a aVar3 = wg.a.f34232g;
                yg.e b9 = aVar2.b(kVar2);
                if (b9 != null) {
                    aVar2.f34233a.add(b9);
                    return;
                }
                return;
            case 12:
                v this$02 = (v) this.f30278b;
                nk.b bVar5 = (nk.b) this.f30279c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.A(bVar5);
                return;
            case 13:
                i1 this$03 = (i1) this.f30278b;
                hm.g item = (hm.g) this.f30279c;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(item, "$item");
                this$03.K(item, gm.a.LIKE);
                return;
            case 14:
                j this$04 = (j) this.f30278b;
                TextView textView2 = (TextView) this.f30279c;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                j.b bVar6 = j.f21586h1;
                this$04.t0().H.getLocationOnScreen(iArr3);
                textView2.getLocationOnScreen(iArr4);
                int height2 = (textView2.getHeight() + iArr4[1]) - iArr3[1];
                ViewGroup.LayoutParams layoutParams2 = this$04.t0().I.getLayoutParams();
                Intrinsics.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = height2;
                this$04.t0().I.setLayoutParams(marginLayoutParams2);
                return;
            case 15:
                ys viewBinding = (ys) this.f30278b;
                mo.g this$05 = (mo.g) this.f30279c;
                int i14 = mo.g.f23377g;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                int height3 = viewBinding.D.getHeight();
                o<Integer> oVar = this$05.f23379e.X0;
                Integer num = (Integer) lj.g.a(oVar);
                if (num != null) {
                    i11 = num.intValue() + height3;
                }
                oVar.s(Integer.valueOf(i11));
                return;
            case 16:
                ws viewBinding2 = (ws) this.f30278b;
                b0 this$06 = (b0) this.f30279c;
                int i15 = b0.f23355f;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                int height4 = viewBinding2.C.getHeight();
                o<Integer> oVar2 = this$06.f23357e.Z0;
                Integer num2 = (Integer) lj.g.a(oVar2);
                if (num2 != null) {
                    i10 = num2.intValue() + height4;
                }
                oVar2.s(Integer.valueOf(i10));
                return;
        }
    }

    public /* synthetic */ b(String str, int i10, Object obj) {
        this.f30277a = i10;
        this.f30279c = obj;
        this.f30278b = str;
    }
}
