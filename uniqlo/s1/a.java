package s1;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.a;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.hls.playlist.a;
import androidx.media3.exoplayer.source.i;
import com.appsflyer.internal.AFi1cSDK;
import com.appsflyer.internal.AFi1iSDK;
import com.google.android.gms.tasks.TaskCompletionSource;
import d2.k;
import d2.o;
import d2.y;
import fg.a;
import h2.a1;
import h2.c1;
import h2.f;
import h2.i0;
import h5.w;
import i5.d;
import i9.o1;
import ij.c4;
import ij.io;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.g;
import ln.f;
import p9.n;
import pg.v;
import r5.a;
import re.p;
import se.h;
import yg.e;
import z2.l;
import z7.u;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30274a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30275b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30276c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f30274a = i10;
        this.f30275b = obj;
        this.f30276c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        a.InterfaceC0183a<T> interfaceC0183a;
        int i11 = 0;
        switch (this.f30274a) {
            case 1:
                o oVar = (o) this.f30275b;
                o.a aVar = (o.a) this.f30276c;
                synchronized (oVar.f11333c) {
                    i10 = oVar.f11334d;
                }
                aVar.a(i10);
                return;
            case 2:
                i0 i0Var = (i0) this.f30275b;
                c1 c1Var = (c1) this.f30276c;
                i0Var.getClass();
                try {
                    synchronized (c1Var) {
                    }
                    try {
                        c1Var.f15166a.r(c1Var.f15169d, c1Var.f15170e);
                        return;
                    } finally {
                        c1Var.b(true);
                    }
                } catch (ExoPlaybackException e10) {
                    k.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 3:
                a1.a aVar2 = (a1.a) this.f30275b;
                Pair pair = (Pair) this.f30276c;
                aVar2.f15126b.h.S(((Integer) pair.first).intValue(), (i.b) pair.second);
                return;
            case 4:
                a.C0041a c0041a = (a.C0041a) this.f30275b;
                f fVar = (f) this.f30276c;
                c0041a.getClass();
                int i12 = y.f11361a;
                c0041a.f4469b.t(fVar);
                return;
            case 5:
                b.a aVar3 = (b.a) this.f30275b;
                ((androidx.media3.exoplayer.drm.b) this.f30276c).h0(aVar3.f4653a, aVar3.f4654b);
                return;
            case 6:
                a.b bVar = (a.b) this.f30275b;
                Uri uri = (Uri) this.f30276c;
                bVar.f4744q = false;
                bVar.b(uri);
                return;
            case 7:
                l.a aVar4 = (l.a) this.f30275b;
                f fVar2 = (f) this.f30276c;
                aVar4.getClass();
                synchronized (fVar2) {
                }
                l lVar = aVar4.f37956b;
                int i13 = y.f11361a;
                lVar.c(fVar2);
                return;
            case 8:
                n4.l this$0 = (n4.l) this.f30275b;
                String query = (String) this.f30276c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(query, "$query");
                this$0.getClass();
                throw null;
            case 9:
                d this$02 = (d) this.f30275b;
                w token = (w) this.f30276c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(token, "$token");
                this$02.f16898b.d(token, 3);
                return;
            case 10:
                q5.w wVar = (q5.w) this.f30275b;
                r5.c cVar = (r5.c) this.f30276c;
                if (!(wVar.f28143a.f29015a instanceof a.b)) {
                    cVar.k(wVar.f28146d.a());
                    return;
                } else {
                    cVar.cancel(true);
                    return;
                }
            case 11:
                ((AFi1cSDK) this.f30275b).registerClient((Runnable) this.f30276c);
                return;
            case 12:
                AFi1iSDK.a((AFi1iSDK) this.f30275b, (Context) this.f30276c);
                return;
            case 13:
                u this$03 = (u) this.f30275b;
                List mergedCoupons = (List) this.f30276c;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(mergedCoupons, "$mergedCoupons");
                this$03.f38134b.m();
                this$03.f38134b.h(mergedCoupons);
                return;
            case 14:
                n this$04 = (n) this.f30275b;
                Boolean bool = (Boolean) this.f30276c;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                o1 t02 = this$04.t0();
                Intrinsics.c(bool);
                if (bool.booleanValue()) {
                    i11 = 8;
                }
                t02.F.setVisibility(i11);
                return;
            case 15:
                p pVar = (p) this.f30275b;
                fg.b<T> bVar2 = (fg.b) this.f30276c;
                if (pVar.f29660b == p.f29658d) {
                    synchronized (pVar) {
                        interfaceC0183a = pVar.f29659a;
                        pVar.f29659a = null;
                        pVar.f29660b = bVar2;
                    }
                    interfaceC0183a.f(bVar2);
                    return;
                }
                throw new IllegalStateException("provide() can be called only once.");
            case 16:
                Runnable runnable = (Runnable) this.f30275b;
                h.b bVar3 = (h.b) this.f30276c;
                try {
                    runnable.run();
                    return;
                } catch (Exception e11) {
                    h.this.p(e11);
                    return;
                }
            case 17:
                com.google.firebase.messaging.o oVar2 = (com.google.firebase.messaging.o) this.f30275b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f30276c;
                oVar2.getClass();
                try {
                    taskCompletionSource.setResult(oVar2.a());
                    return;
                } catch (Exception e12) {
                    taskCompletionSource.setException(e12);
                    return;
                }
            case 18:
                v vVar = (v) this.f30275b;
                Context context = (Context) this.f30276c;
                if (vVar.f27491a == null && context != null) {
                    vVar.f27491a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
                    return;
                }
                return;
            case 19:
                wg.a aVar5 = (wg.a) this.f30275b;
                com.google.firebase.perf.util.k kVar = (com.google.firebase.perf.util.k) this.f30276c;
                rg.a aVar6 = wg.a.f34232g;
                e b9 = aVar5.b(kVar);
                if (b9 != null) {
                    aVar5.f34233a.add(b9);
                    return;
                }
                return;
            case 20:
                xg.d dVar = (xg.d) this.f30275b;
                xg.b bVar4 = (xg.b) this.f30276c;
                rg.a aVar7 = xg.d.f35709z;
                dVar.getClass();
                dVar.d(bVar4.f35691a, bVar4.f35692b);
                return;
            case 21:
                ((eh.f) this.f30275b).a((eh.e) this.f30276c);
                return;
            case 22:
                c4 viewBinding = (c4) this.f30275b;
                f.j this$05 = (f.j) this.f30276c;
                int i14 = f.j.f22657f;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                int height = viewBinding.C.getHeight();
                h1.o<Integer> oVar3 = this$05.f22659e.F1;
                Integer num = (Integer) g.a(oVar3);
                if (num != null) {
                    i11 = num.intValue() + height;
                }
                oVar3.s(Integer.valueOf(i11));
                return;
            default:
                po.p this$06 = (po.p) this.f30275b;
                TextView textView = (TextView) this.f30276c;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                io ioVar = this$06.f27825w0;
                if (ioVar != null) {
                    ioVar.M.getLocationOnScreen(iArr);
                    textView.getLocationOnScreen(iArr2);
                    int height2 = (textView.getHeight() + iArr2[1]) - iArr[1];
                    io ioVar2 = this$06.f27825w0;
                    if (ioVar2 != null) {
                        ViewGroup.LayoutParams layoutParams = ioVar2.E.getLayoutParams();
                        Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.bottomMargin = height2 + 125;
                        io ioVar3 = this$06.f27825w0;
                        if (ioVar3 != null) {
                            ioVar3.E.setLayoutParams(marginLayoutParams);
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
        }
    }
}
