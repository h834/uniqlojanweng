package sf;

import ag.m;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import mp.t;
import qf.p;
import uf.d;
import uf.f;
import uf.h;
import uf.i;
import uf.j;
import uf.n;
import uf.o;
import uf.p;
import uf.v;

/* compiled from: FirebaseInAppMessagingDisplay.java */
/* loaded from: classes2.dex */
public final class d extends f.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf.c f30779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f30780f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f30781i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ sf.a f30782p;

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 4) {
                d dVar = d.this;
                p pVar = dVar.f30782p.f30768s;
                if (pVar != null) {
                    ((m) pVar).f(p.a.UNKNOWN_DISMISS_TYPE);
                }
                sf.a aVar = dVar.f30782p;
                aVar.getClass();
                t.x("Dismissing fiam");
                aVar.a(dVar.f30780f);
                aVar.f30767r = null;
                aVar.f30768s = null;
                return true;
            }
            return false;
        }
    }

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* loaded from: classes2.dex */
    public class b implements p.a {
        public b() {
        }

        @Override // uf.p.a
        public final void a() {
            d dVar = d.this;
            sf.a aVar = dVar.f30782p;
            if (aVar.f30767r != null && aVar.f30768s != null) {
                t.D("Impression timer onFinish for: " + dVar.f30782p.f30767r.f12938b.f12924a);
                ((m) dVar.f30782p.f30768s).b();
            }
        }
    }

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* loaded from: classes2.dex */
    public class c implements p.a {
        public c() {
        }

        @Override // uf.p.a
        public final void a() {
            qf.p pVar;
            d dVar = d.this;
            sf.a aVar = dVar.f30782p;
            if (aVar.f30767r != null && (pVar = aVar.f30768s) != null) {
                ((m) pVar).f(p.a.AUTO);
            }
            sf.a aVar2 = dVar.f30782p;
            aVar2.getClass();
            t.x("Dismissing fiam");
            aVar2.a(dVar.f30780f);
            aVar2.f30767r = null;
            aVar2.f30768s = null;
        }
    }

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* renamed from: sf.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0430d implements Runnable {
        public RunnableC0430d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean isShown;
            View.OnTouchListener iVar;
            Point point;
            d dVar = d.this;
            j jVar = dVar.f30782p.f30763f;
            vf.c cVar = jVar.f32524a;
            if (cVar == null) {
                isShown = false;
            } else {
                isShown = cVar.e().isShown();
            }
            vf.c cVar2 = dVar.f30779e;
            if (isShown) {
                t.C("Fiam already active. Cannot show new Fiam.");
            } else {
                Activity activity = dVar.f30780f;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    n a10 = cVar2.a();
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(a10.f32534g.intValue(), a10.h.intValue(), 1003, a10.f32532e.intValue(), -3);
                    Rect a11 = j.a(activity);
                    if ((a10.f32533f.intValue() & 48) == 48) {
                        layoutParams.y = a11.top;
                    }
                    layoutParams.dimAmount = 0.3f;
                    layoutParams.gravity = a10.f32533f.intValue();
                    layoutParams.windowAnimations = 0;
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    windowManager.addView(cVar2.e(), layoutParams);
                    Rect a12 = j.a(activity);
                    t.B("Inset (top, bottom)", a12.top, a12.bottom);
                    t.B("Inset (left, right)", a12.left, a12.right);
                    if (cVar2 instanceof vf.a) {
                        h hVar = new h(cVar2);
                        if (a10.f32534g.intValue() == -1) {
                            iVar = new v(cVar2.b(), hVar);
                        } else {
                            iVar = new i(cVar2.b(), hVar, layoutParams, windowManager, cVar2);
                        }
                        cVar2.b().setOnTouchListener(iVar);
                    }
                    jVar.f32524a = cVar2;
                } else {
                    t.C("Activity is finishing or does not have valid window token. Cannot show FIAM.");
                }
            }
            if (cVar2.a().f32536j.booleanValue()) {
                sf.a aVar = dVar.f30782p;
                uf.d dVar2 = aVar.f30766q;
                ViewGroup e10 = cVar2.e();
                d.b bVar = d.b.TOP;
                dVar2.getClass();
                e10.setAlpha(0.0f);
                point = d.b.getPoint(bVar, e10);
                e10.animate().translationX(point.x).translationY(point.y).setDuration(1L).setListener(new uf.c(e10, aVar.f30765p));
            }
        }
    }

    public d(sf.a aVar, vf.c cVar, Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f30782p = aVar;
        this.f30779e = cVar;
        this.f30780f = activity;
        this.f30781i = onGlobalLayoutListener;
    }

    @Override // uf.f.a
    public final void l() {
        vf.c cVar = this.f30779e;
        if (!cVar.a().f32535i.booleanValue()) {
            cVar.e().setOnTouchListener(new a());
        }
        sf.a aVar = this.f30782p;
        uf.p pVar = aVar.f30761d;
        b bVar = new b();
        pVar.getClass();
        pVar.f32539a = new o(5000L, bVar).start();
        if (cVar.a().f32537k.booleanValue()) {
            c cVar2 = new c();
            uf.p pVar2 = aVar.f30762e;
            pVar2.getClass();
            pVar2.f32539a = new o(20000L, cVar2).start();
        }
        this.f30780f.runOnUiThread(new RunnableC0430d());
    }
}
