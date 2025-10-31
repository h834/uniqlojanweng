package f4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.media3.ui.c;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PlayerControlViewLayoutManager.java */
/* loaded from: classes.dex */
public final class q {
    public boolean A;
    public boolean B;

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.ui.c f13529a;

    /* renamed from: b, reason: collision with root package name */
    public final View f13530b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f13531c;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f13532d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f13533e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f13534f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f13535g;
    public final ViewGroup h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f13536i;

    /* renamed from: j, reason: collision with root package name */
    public final View f13537j;

    /* renamed from: k, reason: collision with root package name */
    public final View f13538k;

    /* renamed from: l, reason: collision with root package name */
    public final AnimatorSet f13539l;

    /* renamed from: m, reason: collision with root package name */
    public final AnimatorSet f13540m;

    /* renamed from: n, reason: collision with root package name */
    public final AnimatorSet f13541n;

    /* renamed from: o, reason: collision with root package name */
    public final AnimatorSet f13542o;

    /* renamed from: p, reason: collision with root package name */
    public final AnimatorSet f13543p;

    /* renamed from: q, reason: collision with root package name */
    public final ValueAnimator f13544q;

    /* renamed from: r, reason: collision with root package name */
    public final ValueAnimator f13545r;

    /* renamed from: s, reason: collision with root package name */
    public final j f13546s;

    /* renamed from: t, reason: collision with root package name */
    public final m f13547t;

    /* renamed from: v, reason: collision with root package name */
    public final j f13548v;

    /* renamed from: x, reason: collision with root package name */
    public final n f13550x;
    public final androidx.activity.e u = new androidx.activity.e(this, 9);

    /* renamed from: w, reason: collision with root package name */
    public final n1.g f13549w = new n1.g(this, 4);
    public boolean C = true;

    /* renamed from: z, reason: collision with root package name */
    public int f13552z = 0;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f13551y = new ArrayList();

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q qVar = q.this;
            View view = qVar.f13530b;
            if (view != null) {
                view.setVisibility(4);
            }
            ViewGroup viewGroup = qVar.f13531c;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            ViewGroup viewGroup2 = qVar.f13533e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q qVar = q.this;
            View view = qVar.f13537j;
            if ((view instanceof androidx.media3.ui.b) && !qVar.A) {
                androidx.media3.ui.b bVar = (androidx.media3.ui.b) view;
                ValueAnimator valueAnimator = bVar.M;
                if (valueAnimator.isStarted()) {
                    valueAnimator.cancel();
                }
                valueAnimator.setFloatValues(bVar.N, 0.0f);
                valueAnimator.setDuration(250L);
                valueAnimator.start();
            }
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10;
            q qVar = q.this;
            View view = qVar.f13530b;
            if (view != null) {
                view.setVisibility(0);
            }
            ViewGroup viewGroup = qVar.f13531c;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = qVar.f13533e;
            if (viewGroup2 != null) {
                if (qVar.A) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                viewGroup2.setVisibility(i10);
            }
            View view2 = qVar.f13537j;
            if ((view2 instanceof androidx.media3.ui.b) && !qVar.A) {
                androidx.media3.ui.b bVar = (androidx.media3.ui.b) view2;
                ValueAnimator valueAnimator = bVar.M;
                if (valueAnimator.isStarted()) {
                    valueAnimator.cancel();
                }
                bVar.O = false;
                valueAnimator.setFloatValues(bVar.N, 1.0f);
                valueAnimator.setDuration(250L);
                valueAnimator.start();
            }
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.ui.c f13555a;

        public c(androidx.media3.ui.c cVar) {
            this.f13555a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q qVar = q.this;
            qVar.i(1);
            if (qVar.B) {
                this.f13555a.post(qVar.f13546s);
                qVar.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q.this.i(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.ui.c f13557a;

        public d(androidx.media3.ui.c cVar) {
            this.f13557a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q qVar = q.this;
            qVar.i(2);
            if (qVar.B) {
                this.f13557a.post(qVar.f13546s);
                qVar.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q.this.i(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.ui.c f13559a;

        public e(androidx.media3.ui.c cVar) {
            this.f13559a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q qVar = q.this;
            qVar.i(2);
            if (qVar.B) {
                this.f13559a.post(qVar.f13546s);
                qVar.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q.this.i(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q.this.i(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q.this.i(4);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q.this.i(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q.this.i(4);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {
        public h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = q.this.f13534f;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            q qVar = q.this;
            ViewGroup viewGroup = qVar.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                qVar.h.setTranslationX(r0.getWidth());
                ViewGroup viewGroup2 = qVar.h;
                viewGroup2.scrollTo(viewGroup2.getWidth(), 0);
            }
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* loaded from: classes.dex */
    public class i extends AnimatorListenerAdapter {
        public i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = q.this.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ViewGroup viewGroup = q.this.f13534f;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f4.j] */
    /* JADX WARN: Type inference failed for: r0v3, types: [f4.j] */
    public q(androidx.media3.ui.c cVar) {
        this.f13529a = cVar;
        final int i10 = 0;
        this.f13546s = new Runnable(this) { // from class: f4.j

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f13517b;

            {
                this.f13517b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i11 = i10;
                q qVar = this.f13517b;
                switch (i11) {
                    case 0:
                        qVar.k();
                        return;
                    default:
                        qVar.f13539l.start();
                        qVar.f13529a.postDelayed(qVar.u, 2000L);
                        return;
                }
            }
        };
        this.f13547t = new m(this, i10);
        final int i11 = 1;
        this.f13548v = new Runnable(this) { // from class: f4.j

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f13517b;

            {
                this.f13517b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i112 = i11;
                q qVar = this.f13517b;
                switch (i112) {
                    case 0:
                        qVar.k();
                        return;
                    default:
                        qVar.f13539l.start();
                        qVar.f13529a.postDelayed(qVar.u, 2000L);
                        return;
                }
            }
        };
        this.f13550x = new n(this, i10);
        this.f13530b = cVar.findViewById(R.id.exo_controls_background);
        this.f13531c = (ViewGroup) cVar.findViewById(R.id.exo_center_controls);
        this.f13533e = (ViewGroup) cVar.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) cVar.findViewById(R.id.exo_bottom_bar);
        this.f13532d = viewGroup;
        this.f13536i = (ViewGroup) cVar.findViewById(R.id.exo_time);
        View findViewById = cVar.findViewById(R.id.exo_progress);
        this.f13537j = findViewById;
        this.f13534f = (ViewGroup) cVar.findViewById(R.id.exo_basic_controls);
        this.f13535g = (ViewGroup) cVar.findViewById(R.id.exo_extra_controls);
        this.h = (ViewGroup) cVar.findViewById(R.id.exo_extra_controls_scroll_view);
        View findViewById2 = cVar.findViewById(R.id.exo_overflow_show);
        this.f13538k = findViewById2;
        View findViewById3 = cVar.findViewById(R.id.exo_overflow_hide);
        int i12 = 2;
        if (findViewById2 != null && findViewById3 != null) {
            findViewById2.setOnClickListener(new f4.e(this, i12));
            findViewById3.setOnClickListener(new o(this, i10));
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f4.p
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q qVar = q.this;
                qVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qVar.f13530b;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ViewGroup viewGroup2 = qVar.f13531c;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(floatValue);
                }
                ViewGroup viewGroup3 = qVar.f13533e;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(floatValue);
                }
            }
        });
        ofFloat.addListener(new a());
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new k(this, 1));
        ofFloat2.addListener(new b());
        Resources resources = cVar.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f13539l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(cVar));
        animatorSet.play(ofFloat).with(e(findViewById, 0.0f, dimension)).with(e(viewGroup, 0.0f, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f13540m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(cVar));
        animatorSet2.play(e(findViewById, dimension, dimension2)).with(e(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f13541n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(cVar));
        animatorSet3.play(ofFloat).with(e(findViewById, 0.0f, dimension2)).with(e(viewGroup, 0.0f, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f13542o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(ofFloat2).with(e(findViewById, dimension, 0.0f)).with(e(viewGroup, dimension, 0.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f13543p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(ofFloat2).with(e(findViewById, dimension2, 0.0f)).with(e(viewGroup, dimension2, 0.0f));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f13544q = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new k(this, 0));
        ofFloat3.addListener(new h());
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f13545r = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new l(this, 0));
        ofFloat4.addListener(new i());
    }

    public static void a(q qVar, View view) {
        qVar.g();
        if (view.getId() == R.id.exo_overflow_show) {
            qVar.f13544q.start();
        } else if (view.getId() == R.id.exo_overflow_hide) {
            qVar.f13545r.start();
        }
    }

    public static int d(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        return width;
    }

    public static ObjectAnimator e(View view, float f10, float f11) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    public static boolean j(View view) {
        int id2 = view.getId();
        if (id2 != R.id.exo_bottom_bar && id2 != R.id.exo_prev && id2 != R.id.exo_next && id2 != R.id.exo_rew && id2 != R.id.exo_rew_with_amount && id2 != R.id.exo_ffwd && id2 != R.id.exo_ffwd_with_amount) {
            return false;
        }
        return true;
    }

    public final void b(float f10) {
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setTranslationX((int) ((1.0f - f10) * viewGroup.getWidth()));
        }
        ViewGroup viewGroup2 = this.f13536i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup3 = this.f13534f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f10);
        }
    }

    public final boolean c(View view) {
        if (view != null && this.f13551y.contains(view)) {
            return true;
        }
        return false;
    }

    public final void f() {
        androidx.media3.ui.c cVar = this.f13529a;
        cVar.removeCallbacks(this.f13549w);
        cVar.removeCallbacks(this.f13547t);
        cVar.removeCallbacks(this.f13548v);
        cVar.removeCallbacks(this.u);
    }

    public final void g() {
        if (this.f13552z == 3) {
            return;
        }
        f();
        androidx.media3.ui.c cVar = this.f13529a;
        int showTimeoutMs = cVar.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.C) {
                long j10 = showTimeoutMs;
                if (j10 >= 0) {
                    cVar.postDelayed(this.f13549w, j10);
                    return;
                }
                return;
            }
            if (this.f13552z == 1) {
                cVar.postDelayed(this.u, 2000L);
                return;
            }
            long j11 = showTimeoutMs;
            if (j11 >= 0) {
                cVar.postDelayed(this.f13548v, j11);
            }
        }
    }

    public final void h(View view, boolean z10) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = this.f13551y;
        if (!z10) {
            view.setVisibility(8);
            arrayList.remove(view);
            return;
        }
        if (this.A && j(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        arrayList.add(view);
    }

    public final void i(int i10) {
        int i11 = this.f13552z;
        this.f13552z = i10;
        androidx.media3.ui.c cVar = this.f13529a;
        if (i10 == 2) {
            cVar.setVisibility(8);
        } else if (i11 == 2) {
            cVar.setVisibility(0);
        }
        if (i11 != i10) {
            Iterator<c.l> it = cVar.f5328d.iterator();
            while (it.hasNext()) {
                it.next().G(cVar.getVisibility());
            }
        }
    }

    public final void k() {
        if (!this.C) {
            i(0);
            g();
            return;
        }
        int i10 = this.f13552z;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return;
                    }
                } else {
                    this.B = true;
                }
            } else {
                this.f13543p.start();
            }
        } else {
            this.f13542o.start();
        }
        g();
    }
}
