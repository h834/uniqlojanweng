package u5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import c6.e;
import f6.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: LottieDrawable.java */
/* loaded from: classes.dex */
public final class i extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f32079a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public u5.c f32080b;

    /* renamed from: c, reason: collision with root package name */
    public final g6.d f32081c;

    /* renamed from: d, reason: collision with root package name */
    public float f32082d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32083e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f32084f;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<n> f32085i;

    /* renamed from: p, reason: collision with root package name */
    public ImageView.ScaleType f32086p;

    /* renamed from: q, reason: collision with root package name */
    public y5.b f32087q;

    /* renamed from: r, reason: collision with root package name */
    public String f32088r;

    /* renamed from: s, reason: collision with root package name */
    public y5.a f32089s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f32090t;
    public c6.c u;

    /* renamed from: v, reason: collision with root package name */
    public int f32091v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f32092w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f32093x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f32094y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f32095z;

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class a implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f32096a;

        public a(String str) {
            this.f32096a = str;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.k(this.f32096a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class b implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f32098a;

        public b(int i10) {
            this.f32098a = i10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.g(this.f32098a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class c implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f32100a;

        public c(float f10) {
            this.f32100a = f10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.o(this.f32100a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class d implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z5.e f32102a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f32103b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h6.c f32104c;

        public d(z5.e eVar, Object obj, h6.c cVar) {
            this.f32102a = eVar;
            this.f32103b = obj;
            this.f32104c = cVar;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.a(this.f32102a, this.f32103b, this.f32104c);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f10;
            i iVar = i.this;
            c6.c cVar = iVar.u;
            if (cVar != null) {
                g6.d dVar = iVar.f32081c;
                u5.c cVar2 = dVar.f14638r;
                if (cVar2 == null) {
                    f10 = 0.0f;
                } else {
                    float f11 = dVar.f14634f;
                    float f12 = cVar2.f32059k;
                    f10 = (f11 - f12) / (cVar2.f32060l - f12);
                }
                cVar.p(f10);
            }
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class f implements n {
        public f() {
        }

        @Override // u5.i.n
        public final void run() {
            i.this.e();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class g implements n {
        public g() {
        }

        @Override // u5.i.n
        public final void run() {
            i.this.f();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class h implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f32109a;

        public h(int i10) {
            this.f32109a = i10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.l(this.f32109a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* renamed from: u5.i$i, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0452i implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f32111a;

        public C0452i(float f10) {
            this.f32111a = f10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.n(this.f32111a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class j implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f32113a;

        public j(int i10) {
            this.f32113a = i10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.h(this.f32113a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class k implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f32115a;

        public k(float f10) {
            this.f32115a = f10;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.j(this.f32115a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class l implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f32117a;

        public l(String str) {
            this.f32117a = str;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.m(this.f32117a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public class m implements n {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f32119a;

        public m(String str) {
            this.f32119a = str;
        }

        @Override // u5.i.n
        public final void run() {
            i.this.i(this.f32119a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: classes.dex */
    public interface n {
        void run();
    }

    public i() {
        g6.d dVar = new g6.d();
        this.f32081c = dVar;
        this.f32082d = 1.0f;
        this.f32083e = true;
        this.f32084f = false;
        new HashSet();
        this.f32085i = new ArrayList<>();
        e eVar = new e();
        this.f32091v = 255;
        this.f32094y = true;
        this.f32095z = false;
        dVar.addUpdateListener(eVar);
    }

    public final <T> void a(z5.e eVar, T t7, h6.c cVar) {
        float f10;
        c6.c cVar2 = this.u;
        if (cVar2 == null) {
            this.f32085i.add(new d(eVar, t7, cVar));
            return;
        }
        boolean z10 = true;
        if (eVar == z5.e.f38065c) {
            cVar2.c(cVar, t7);
        } else {
            z5.f fVar = eVar.f38067b;
            if (fVar != null) {
                fVar.c(cVar, t7);
            } else {
                ArrayList arrayList = new ArrayList();
                this.u.h(eVar, 0, arrayList, new z5.e(new String[0]));
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((z5.e) arrayList.get(i10)).f38067b.c(cVar, t7);
                }
                z10 = true ^ arrayList.isEmpty();
            }
        }
        if (z10) {
            invalidateSelf();
            if (t7 == u5.n.A) {
                g6.d dVar = this.f32081c;
                u5.c cVar3 = dVar.f14638r;
                if (cVar3 == null) {
                    f10 = 0.0f;
                } else {
                    float f11 = dVar.f14634f;
                    float f12 = cVar3.f32059k;
                    f10 = (f11 - f12) / (cVar3.f32060l - f12);
                }
                o(f10);
            }
        }
    }

    public final void b() {
        u5.c cVar = this.f32080b;
        c.a aVar = e6.p.f12538a;
        Rect rect = cVar.f32058j;
        c6.e eVar = new c6.e(Collections.emptyList(), cVar, "__container", -1L, e.a.PRE_COMP, -1L, null, Collections.emptyList(), new a6.g(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), e.b.NONE, null, false);
        u5.c cVar2 = this.f32080b;
        this.u = new c6.c(this, eVar, cVar2.f32057i, cVar2);
    }

    public final void c() {
        g6.d dVar = this.f32081c;
        if (dVar.f14639s) {
            dVar.cancel();
        }
        this.f32080b = null;
        this.u = null;
        this.f32087q = null;
        dVar.f14638r = null;
        dVar.f14636p = -2.1474836E9f;
        dVar.f14637q = 2.1474836E9f;
        invalidateSelf();
    }

    public final void d(@NonNull Canvas canvas) {
        float f10;
        float f11;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView.ScaleType scaleType2 = this.f32086p;
        Matrix matrix = this.f32079a;
        int i10 = -1;
        if (scaleType == scaleType2) {
            if (this.u != null) {
                Rect bounds = getBounds();
                float width = bounds.width() / this.f32080b.f32058j.width();
                float height = bounds.height() / this.f32080b.f32058j.height();
                if (this.f32094y) {
                    float min = Math.min(width, height);
                    if (min < 1.0f) {
                        f11 = 1.0f / min;
                        width /= f11;
                        height /= f11;
                    } else {
                        f11 = 1.0f;
                    }
                    if (f11 > 1.0f) {
                        i10 = canvas.save();
                        float width2 = bounds.width() / 2.0f;
                        float height2 = bounds.height() / 2.0f;
                        float f12 = width2 * min;
                        float f13 = min * height2;
                        canvas.translate(width2 - f12, height2 - f13);
                        canvas.scale(f11, f11, f12, f13);
                    }
                }
                matrix.reset();
                matrix.preScale(width, height);
                this.u.f(canvas, matrix, this.f32091v);
                if (i10 > 0) {
                    canvas.restoreToCount(i10);
                    return;
                }
                return;
            }
            return;
        }
        if (this.u != null) {
            float f14 = this.f32082d;
            float min2 = Math.min(canvas.getWidth() / this.f32080b.f32058j.width(), canvas.getHeight() / this.f32080b.f32058j.height());
            if (f14 > min2) {
                f10 = this.f32082d / min2;
            } else {
                min2 = f14;
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                i10 = canvas.save();
                float width3 = this.f32080b.f32058j.width() / 2.0f;
                float height3 = this.f32080b.f32058j.height() / 2.0f;
                float f15 = width3 * min2;
                float f16 = height3 * min2;
                float f17 = this.f32082d;
                canvas.translate((width3 * f17) - f15, (f17 * height3) - f16);
                canvas.scale(f10, f10, f15, f16);
            }
            matrix.reset();
            matrix.preScale(min2, min2);
            this.u.f(canvas, matrix, this.f32091v);
            if (i10 > 0) {
                canvas.restoreToCount(i10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f32095z = false;
        if (this.f32084f) {
            try {
                d(canvas);
            } catch (Throwable unused) {
                g6.c.f14630a.getClass();
            }
        } else {
            d(canvas);
        }
        mp.t.p();
    }

    public final void e() {
        float d5;
        float c10;
        if (this.u == null) {
            this.f32085i.add(new f());
            return;
        }
        boolean z10 = this.f32083e;
        g6.d dVar = this.f32081c;
        if (z10 || dVar.getRepeatCount() == 0) {
            dVar.f14639s = true;
            boolean e10 = dVar.e();
            Iterator it = dVar.f14628b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationStart(dVar, e10);
            }
            if (dVar.e()) {
                d5 = dVar.c();
            } else {
                d5 = dVar.d();
            }
            dVar.g((int) d5);
            dVar.f14633e = 0L;
            dVar.f14635i = 0;
            if (dVar.f14639s) {
                dVar.f(false);
                Choreographer.getInstance().postFrameCallback(dVar);
            }
        }
        if (!this.f32083e) {
            if (dVar.f14631c < 0.0f) {
                c10 = dVar.d();
            } else {
                c10 = dVar.c();
            }
            g((int) c10);
            dVar.f(true);
            boolean e11 = dVar.e();
            Iterator it2 = dVar.f14628b.iterator();
            while (it2.hasNext()) {
                ((Animator.AnimatorListener) it2.next()).onAnimationEnd(dVar, e11);
            }
        }
    }

    public final void f() {
        float c10;
        if (this.u == null) {
            this.f32085i.add(new g());
            return;
        }
        boolean z10 = this.f32083e;
        g6.d dVar = this.f32081c;
        if (z10 || dVar.getRepeatCount() == 0) {
            dVar.f14639s = true;
            dVar.f(false);
            Choreographer.getInstance().postFrameCallback(dVar);
            dVar.f14633e = 0L;
            if (dVar.e() && dVar.f14634f == dVar.d()) {
                dVar.f14634f = dVar.c();
            } else if (!dVar.e() && dVar.f14634f == dVar.c()) {
                dVar.f14634f = dVar.d();
            }
        }
        if (!this.f32083e) {
            if (dVar.f14631c < 0.0f) {
                c10 = dVar.d();
            } else {
                c10 = dVar.c();
            }
            g((int) c10);
            dVar.f(true);
            boolean e10 = dVar.e();
            Iterator it = dVar.f14628b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationEnd(dVar, e10);
            }
        }
    }

    public final void g(int i10) {
        if (this.f32080b == null) {
            this.f32085i.add(new b(i10));
        } else {
            this.f32081c.g(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f32091v;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.f32080b == null) {
            return -1;
        }
        return (int) (r0.f32058j.height() * this.f32082d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.f32080b == null) {
            return -1;
        }
        return (int) (r0.f32058j.width() * this.f32082d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(int i10) {
        if (this.f32080b == null) {
            this.f32085i.add(new j(i10));
            return;
        }
        g6.d dVar = this.f32081c;
        dVar.i(dVar.f14636p, i10 + 0.99f);
    }

    public final void i(String str) {
        u5.c cVar = this.f32080b;
        if (cVar == null) {
            this.f32085i.add(new m(str));
            return;
        }
        z5.h c10 = cVar.c(str);
        if (c10 != null) {
            h((int) (c10.f38071b + c10.f38072c));
            return;
        }
        throw new IllegalArgumentException(a0.f.i("Cannot find marker with name ", str, "."));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f32095z) {
            return;
        }
        this.f32095z = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        g6.d dVar = this.f32081c;
        if (dVar == null) {
            return false;
        }
        return dVar.f14639s;
    }

    public final void j(float f10) {
        u5.c cVar = this.f32080b;
        if (cVar == null) {
            this.f32085i.add(new k(f10));
            return;
        }
        float f11 = cVar.f32059k;
        float f12 = cVar.f32060l;
        PointF pointF = g6.f.f14641a;
        h((int) androidx.activity.b.a(f12, f11, f10, f11));
    }

    public final void k(String str) {
        u5.c cVar = this.f32080b;
        ArrayList<n> arrayList = this.f32085i;
        if (cVar == null) {
            arrayList.add(new a(str));
            return;
        }
        z5.h c10 = cVar.c(str);
        if (c10 != null) {
            int i10 = (int) c10.f38071b;
            int i11 = ((int) c10.f38072c) + i10;
            if (this.f32080b == null) {
                arrayList.add(new u5.j(this, i10, i11));
                return;
            } else {
                this.f32081c.i(i10, i11 + 0.99f);
                return;
            }
        }
        throw new IllegalArgumentException(a0.f.i("Cannot find marker with name ", str, "."));
    }

    public final void l(int i10) {
        if (this.f32080b == null) {
            this.f32085i.add(new h(i10));
        } else {
            this.f32081c.i(i10, (int) r0.f14637q);
        }
    }

    public final void m(String str) {
        u5.c cVar = this.f32080b;
        if (cVar == null) {
            this.f32085i.add(new l(str));
            return;
        }
        z5.h c10 = cVar.c(str);
        if (c10 != null) {
            l((int) c10.f38071b);
            return;
        }
        throw new IllegalArgumentException(a0.f.i("Cannot find marker with name ", str, "."));
    }

    public final void n(float f10) {
        u5.c cVar = this.f32080b;
        if (cVar == null) {
            this.f32085i.add(new C0452i(f10));
            return;
        }
        float f11 = cVar.f32059k;
        float f12 = cVar.f32060l;
        PointF pointF = g6.f.f14641a;
        l((int) androidx.activity.b.a(f12, f11, f10, f11));
    }

    public final void o(float f10) {
        u5.c cVar = this.f32080b;
        if (cVar == null) {
            this.f32085i.add(new c(f10));
            return;
        }
        float f11 = cVar.f32059k;
        float f12 = cVar.f32060l;
        PointF pointF = g6.f.f14641a;
        this.f32081c.g(androidx.activity.b.a(f12, f11, f10, f11));
        mp.t.p();
    }

    public final void p() {
        if (this.f32080b == null) {
            return;
        }
        float f10 = this.f32082d;
        setBounds(0, 0, (int) (r0.f32058j.width() * f10), (int) (this.f32080b.f32058j.height() * f10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f32091v = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        g6.c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        e();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f32085i.clear();
        g6.d dVar = this.f32081c;
        dVar.f(true);
        boolean e10 = dVar.e();
        Iterator it = dVar.f14628b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(dVar, e10);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
