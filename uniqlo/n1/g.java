package n1;

import a3.j;
import ag.x;
import an.o1;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.widget.ImageView;
import androidx.emoji2.text.d;
import androidx.emoji2.text.g;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1bSDK;
import com.appsflyer.internal.AFg1cSDK;
import com.appsflyer.internal.AFj1vSDK;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.uniqlo.ja.catalogue.util.shiftindicator.a;
import f4.q;
import ij.sl;
import ij.so;
import io.objectbox.BoxStore;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n4.n;
import np.e2;
import pm.l0;
import r0.l;
import r8.s0;
import s0.m;
import um.z;
import yg.m;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23831a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23832b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f23831a = i10;
        this.f23832b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean j10;
        int i10;
        int i11;
        int i12;
        RecyclerView.n nVar;
        RecyclerView recyclerView;
        int i13 = 0;
        boolean z10 = true;
        LinearLayoutManager linearLayoutManager = null;
        switch (this.f23831a) {
            case 0:
                g.b bVar = (g.b) this.f23832b;
                synchronized (bVar.f3282d) {
                    if (bVar.h != null) {
                        try {
                            m d5 = bVar.d();
                            int i14 = d5.f30265e;
                            if (i14 == 2) {
                                synchronized (bVar.f3282d) {
                                }
                            }
                            if (i14 == 0) {
                                try {
                                    int i15 = l.f28965a;
                                    l.a.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                    g.a aVar = bVar.f3281c;
                                    Context context = bVar.f3279a;
                                    aVar.getClass();
                                    Typeface b9 = m0.e.f23021a.b(context, new m[]{d5}, 0);
                                    MappedByteBuffer e10 = m0.l.e(bVar.f3279a, d5.f30261a);
                                    if (e10 != null && b9 != null) {
                                        try {
                                            l.a.a("EmojiCompat.MetadataRepo.create");
                                            androidx.emoji2.text.h hVar = new androidx.emoji2.text.h(b9, h.a(e10));
                                            l.a.b();
                                            l.a.b();
                                            synchronized (bVar.f3282d) {
                                                d.h hVar2 = bVar.h;
                                                if (hVar2 != null) {
                                                    hVar2.b(hVar);
                                                }
                                            }
                                            bVar.b();
                                            return;
                                        } finally {
                                            int i16 = l.f28965a;
                                            l.a.b();
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i14 + ")");
                        } catch (Throwable th3) {
                            synchronized (bVar.f3282d) {
                                d.h hVar3 = bVar.h;
                                if (hVar3 != null) {
                                    hVar3.a(th3);
                                }
                                bVar.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 1:
                DashMediaSource dashMediaSource = (DashMediaSource) this.f23832b;
                int i17 = DashMediaSource.X;
                dashMediaSource.A(false);
                return;
            case 2:
                a3.j jVar = (a3.j) this.f23832b;
                Surface surface = jVar.f227p;
                if (surface != null) {
                    Iterator<j.b> it = jVar.f220a.iterator();
                    while (it.hasNext()) {
                        it.next().x();
                    }
                }
                SurfaceTexture surfaceTexture = jVar.f226i;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                jVar.f226i = null;
                jVar.f227p = null;
                return;
            case 3:
                androidx.media3.ui.c cVar = (androidx.media3.ui.c) this.f23832b;
                float[] fArr = androidx.media3.ui.c.F0;
                cVar.p();
                return;
            case 4:
                ((q) this.f23832b).i(2);
                return;
            case 5:
                x.k(this.f23832b);
                Intrinsics.checkNotNullParameter(null, "this$0");
                throw null;
            case 6:
                n4.l this$0 = (n4.l) this.f23832b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                throw null;
            case 7:
                n this$02 = (n) this.f23832b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                throw null;
            case 8:
                androidx.work.impl.background.systemalarm.c.c((androidx.work.impl.background.systemalarm.c) this.f23832b);
                return;
            case 9:
                AFLogger.AFKeystoreWrapper((AFg1cSDK[]) this.f23832b);
                return;
            case 10:
                AFLogger.values((Function1) this.f23832b);
                return;
            case 11:
                AFd1bSDK.c((AFd1bSDK) this.f23832b);
                return;
            case 12:
                ((AFj1vSDK) this.f23832b).d();
                return;
            case 13:
                s0 this$03 = (s0) this.f23832b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.f29391a.m();
                this$03.f29392b.m();
                this$03.f29393c.m();
                return;
            case 14:
            default:
                BoxStore.n0((String) this.f23832b, true);
                BoxStore.C = null;
                return;
            case 15:
                ((com.google.android.material.timepicker.c) this.f23832b).i();
                return;
            case 16:
                com.google.firebase.installations.a aVar2 = (com.google.firebase.installations.a) this.f23832b;
                Object obj = com.google.firebase.installations.a.f9908m;
                aVar2.b(false);
                return;
            case 17:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f23832b;
                c0 c0Var = FirebaseMessaging.f9928l;
                FirebaseMessaging.a aVar3 = firebaseMessaging.f9936f;
                synchronized (aVar3) {
                    aVar3.a();
                    Boolean bool = aVar3.f9942c;
                    if (bool != null) {
                        j10 = bool.booleanValue();
                    } else {
                        j10 = FirebaseMessaging.this.f9931a.j();
                    }
                }
                if (j10) {
                    firebaseMessaging.f();
                    return;
                }
                return;
            case 18:
                AppStartTrace appStartTrace = (AppStartTrace) this.f23832b;
                if (appStartTrace.f10084x == null) {
                    appStartTrace.f10072c.getClass();
                    appStartTrace.f10084x = new com.google.firebase.perf.util.k();
                    m.b Z = yg.m.Z();
                    Z.z("_experiment_preDrawFoQ");
                    Z.x(appStartTrace.d().f10119a);
                    com.google.firebase.perf.util.k d10 = appStartTrace.d();
                    com.google.firebase.perf.util.k kVar = appStartTrace.f10084x;
                    d10.getClass();
                    Z.y(kVar.f10120b - d10.f10120b);
                    yg.m q10 = Z.q();
                    m.b bVar2 = appStartTrace.f10074e;
                    bVar2.v(q10);
                    appStartTrace.g(bVar2);
                    return;
                }
                return;
            case 19:
                com.journeyapps.barcodescanner.b bVar3 = (com.journeyapps.barcodescanner.b) this.f23832b;
                int i18 = com.journeyapps.barcodescanner.b.f10548n;
                bVar3.getClass();
                Log.d("b", "Finishing due to inactivity");
                bVar3.f10549a.finish();
                return;
            case 20:
                aj.h this$04 = (aj.h) this.f23832b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Handler handler = new Handler(Looper.getMainLooper());
                androidx.activity.l lVar = new androidx.activity.l(this$04, 22);
                this$04.f1032b.getClass();
                handler.postDelayed(lVar, 0L);
                return;
            case 21:
                tl.j this$05 = (tl.j) this.f23832b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.B();
                return;
            case 22:
                l0 this$06 = (l0) this.f23832b;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.f27664p.s0();
                return;
            case 23:
                z this$07 = (z) this.f23832b;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.f32754q.U2(this$07.H.f15069b);
                return;
            case 24:
                com.uniqlo.ja.catalogue.util.shiftindicator.a this$08 = (com.uniqlo.ja.catalogue.util.shiftindicator.a) this.f23832b;
                int i19 = com.uniqlo.ja.catalogue.util.shiftindicator.a.f10827p;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                a.InterfaceC0136a interfaceC0136a = this$08.f10834i;
                if (interfaceC0136a != null) {
                    i10 = interfaceC0136a.getCount();
                } else {
                    i10 = 0;
                }
                ArrayList<ImageView> arrayList = this$08.f10828a;
                if (arrayList.size() < i10) {
                    int size = i10 - arrayList.size();
                    for (int i20 = 0; i20 < size; i20++) {
                        this$08.a(i20);
                    }
                } else if (arrayList.size() > i10) {
                    int size2 = arrayList.size() - i10;
                    for (int i21 = 0; i21 < size2; i21++) {
                        this$08.f();
                    }
                }
                this$08.e();
                a.InterfaceC0136a interfaceC0136a2 = this$08.f10834i;
                if (interfaceC0136a2 != null) {
                    i11 = interfaceC0136a2.a();
                    i12 = 0;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                while (i12 < i11) {
                    ImageView imageView = arrayList.get(i12);
                    Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
                    com.uniqlo.ja.catalogue.util.shiftindicator.a.g(imageView, (int) this$08.f10831d);
                    i12++;
                }
                a.InterfaceC0136a interfaceC0136a3 = this$08.f10834i;
                if (interfaceC0136a3 == null || !interfaceC0136a3.e()) {
                    z10 = false;
                }
                if (z10) {
                    a.InterfaceC0136a interfaceC0136a4 = this$08.f10834i;
                    if (interfaceC0136a4 != null) {
                        interfaceC0136a4.c();
                    }
                    en.d b10 = this$08.b();
                    a.InterfaceC0136a interfaceC0136a5 = this$08.f10834i;
                    if (interfaceC0136a5 != null) {
                        interfaceC0136a5.d(b10);
                    }
                    a.InterfaceC0136a interfaceC0136a6 = this$08.f10834i;
                    if (interfaceC0136a6 != null) {
                        i13 = interfaceC0136a6.a();
                    }
                    b10.b(i13, 0.0f);
                    return;
                }
                return;
            case 25:
                ln.b this$09 = (ln.b) this.f23832b;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                if (this$09.D() && this$09.O != null) {
                    sl slVar = this$09.f22585i0;
                    if (slVar != null) {
                        RecyclerView.n layoutManager = slVar.D.getLayoutManager();
                        if (layoutManager instanceof PagingAdapter.ScrollControlLayoutManager) {
                            linearLayoutManager = (PagingAdapter.ScrollControlLayoutManager) layoutManager;
                        }
                        if (linearLayoutManager != null) {
                            linearLayoutManager.B0(0);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                return;
            case 26:
                on.d this$010 = (on.d) this.f23832b;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                mk.z zVar = this$010.f26728n0;
                if (zVar != null) {
                    zVar.f23302d.c(o1.f1589a);
                    return;
                } else {
                    Intrinsics.k("favoriteTopViewModel");
                    throw null;
                }
            case 27:
                lo.b this$011 = (lo.b) this.f23832b;
                int i22 = lo.b.I0;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                if (this$011.D() && this$011.O != null) {
                    so soVar = this$011.B0;
                    if (soVar != null && (recyclerView = soVar.D) != null) {
                        nVar = recyclerView.getLayoutManager();
                    } else {
                        nVar = null;
                    }
                    if (nVar instanceof GridLayoutManager) {
                        linearLayoutManager = (GridLayoutManager) nVar;
                    }
                    if (linearLayoutManager != null) {
                        linearLayoutManager.p1(this$011.E0, this$011.F0);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ((e2) this.f23832b).e();
                return;
        }
    }
}
