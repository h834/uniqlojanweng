package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import v0.e0;
import v0.v0;

/* compiled from: WindowInsetsAnimationCompat.java */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final e f32885a;

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public WindowInsets f32888a;

        /* renamed from: b, reason: collision with root package name */
        public final int f32889b = 0;

        @NonNull
        public abstract v0 a(@NonNull v0 v0Var, @NonNull List<u0> list);
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class c extends e {

        /* compiled from: WindowInsetsAnimationCompat.java */
        /* loaded from: classes.dex */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            public final b f32890a;

            /* renamed from: b, reason: collision with root package name */
            public v0 f32891b;

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: v0.u0$c$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0464a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ u0 f32892a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ v0 f32893b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ v0 f32894c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f32895d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ View f32896e;

                public C0464a(u0 u0Var, v0 v0Var, v0 v0Var2, int i10, View view) {
                    this.f32892a = u0Var;
                    this.f32893b = v0Var;
                    this.f32894c = v0Var2;
                    this.f32895d = i10;
                    this.f32896e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    v0.e bVar;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    u0 u0Var = this.f32892a;
                    u0Var.f32885a.d(animatedFraction);
                    float b9 = u0Var.f32885a.b();
                    int i10 = Build.VERSION.SDK_INT;
                    v0 v0Var = this.f32893b;
                    if (i10 >= 30) {
                        bVar = new v0.d(v0Var);
                    } else if (i10 >= 29) {
                        bVar = new v0.c(v0Var);
                    } else {
                        bVar = new v0.b(v0Var);
                    }
                    for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                        if ((this.f32895d & i11) == 0) {
                            bVar.c(i11, v0Var.a(i11));
                        } else {
                            m0.b a10 = v0Var.a(i11);
                            m0.b a11 = this.f32894c.a(i11);
                            float f10 = 1.0f - b9;
                            bVar.c(i11, v0.f(a10, (int) (((a10.f23014a - a11.f23014a) * f10) + 0.5d), (int) (((a10.f23015b - a11.f23015b) * f10) + 0.5d), (int) (((a10.f23016c - a11.f23016c) * f10) + 0.5d), (int) (((a10.f23017d - a11.f23017d) * f10) + 0.5d)));
                        }
                    }
                    c.g(this.f32896e, bVar.b(), Collections.singletonList(u0Var));
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* loaded from: classes.dex */
            public class b extends AnimatorListenerAdapter {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ u0 f32897a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ View f32898b;

                public b(u0 u0Var, View view) {
                    this.f32897a = u0Var;
                    this.f32898b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    u0 u0Var = this.f32897a;
                    u0Var.f32885a.d(1.0f);
                    c.e(this.f32898b, u0Var);
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: v0.u0$c$a$c, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class RunnableC0465c implements Runnable {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ View f32899a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ u0 f32900b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f32901c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ValueAnimator f32902d;

                public RunnableC0465c(View view, u0 u0Var, a aVar, ValueAnimator valueAnimator) {
                    this.f32899a = view;
                    this.f32900b = u0Var;
                    this.f32901c = aVar;
                    this.f32902d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.h(this.f32899a, this.f32900b, this.f32901c);
                    this.f32902d.start();
                }
            }

            public a(@NonNull View view, @NonNull jc.g gVar) {
                v0 v0Var;
                v0.e bVar;
                this.f32890a = gVar;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                v0 a10 = e0.j.a(view);
                if (a10 != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        bVar = new v0.d(a10);
                    } else if (i10 >= 29) {
                        bVar = new v0.c(a10);
                    } else {
                        bVar = new v0.b(a10);
                    }
                    v0Var = bVar.b();
                } else {
                    v0Var = null;
                }
                this.f32891b = v0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f32891b = v0.i(view, windowInsets);
                    return c.i(view, windowInsets);
                }
                v0 i10 = v0.i(view, windowInsets);
                if (this.f32891b == null) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    this.f32891b = e0.j.a(view);
                }
                if (this.f32891b == null) {
                    this.f32891b = i10;
                    return c.i(view, windowInsets);
                }
                b j10 = c.j(view);
                if (j10 != null && Objects.equals(j10.f32888a, windowInsets)) {
                    return c.i(view, windowInsets);
                }
                v0 v0Var = this.f32891b;
                int i11 = 0;
                for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                    if (!i10.a(i12).equals(v0Var.a(i12))) {
                        i11 |= i12;
                    }
                }
                if (i11 == 0) {
                    return c.i(view, windowInsets);
                }
                v0 v0Var2 = this.f32891b;
                u0 u0Var = new u0(i11, new DecelerateInterpolator(), 160L);
                e eVar = u0Var.f32885a;
                eVar.d(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(eVar.a());
                m0.b a10 = i10.a(i11);
                m0.b a11 = v0Var2.a(i11);
                int min = Math.min(a10.f23014a, a11.f23014a);
                int i13 = a10.f23015b;
                int i14 = a11.f23015b;
                int min2 = Math.min(i13, i14);
                int i15 = a10.f23016c;
                int i16 = a11.f23016c;
                int min3 = Math.min(i15, i16);
                int i17 = a10.f23017d;
                int i18 = i11;
                int i19 = a11.f23017d;
                a aVar = new a(m0.b.b(min, min2, min3, Math.min(i17, i19)), m0.b.b(Math.max(a10.f23014a, a11.f23014a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i19)));
                c.f(view, u0Var, windowInsets, false);
                duration.addUpdateListener(new C0464a(u0Var, i10, v0Var2, i18, view));
                duration.addListener(new b(u0Var, view));
                x.a(view, new RunnableC0465c(view, u0Var, aVar, duration));
                this.f32891b = i10;
                return c.i(view, windowInsets);
            }
        }

        public c(int i10, DecelerateInterpolator decelerateInterpolator, long j10) {
            super(i10, decelerateInterpolator, j10);
        }

        public static void e(@NonNull View view, @NonNull u0 u0Var) {
            b j10 = j(view);
            if (j10 != null) {
                ((jc.g) j10).f17904c.setTranslationY(0.0f);
                if (j10.f32889b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    e(viewGroup.getChildAt(i10), u0Var);
                }
            }
        }

        public static void f(View view, u0 u0Var, WindowInsets windowInsets, boolean z10) {
            b j10 = j(view);
            if (j10 != null) {
                j10.f32888a = windowInsets;
                if (!z10) {
                    jc.g gVar = (jc.g) j10;
                    View view2 = gVar.f17904c;
                    int[] iArr = gVar.f17907f;
                    view2.getLocationOnScreen(iArr);
                    gVar.f17905d = iArr[1];
                    if (j10.f32889b == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    f(viewGroup.getChildAt(i10), u0Var, windowInsets, z10);
                }
            }
        }

        public static void g(@NonNull View view, @NonNull v0 v0Var, @NonNull List<u0> list) {
            b j10 = j(view);
            if (j10 != null) {
                j10.a(v0Var, list);
                if (j10.f32889b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    g(viewGroup.getChildAt(i10), v0Var, list);
                }
            }
        }

        public static void h(View view, u0 u0Var, a aVar) {
            b j10 = j(view);
            if (j10 != null) {
                jc.g gVar = (jc.g) j10;
                View view2 = gVar.f17904c;
                int[] iArr = gVar.f17907f;
                view2.getLocationOnScreen(iArr);
                int i10 = gVar.f17905d - iArr[1];
                gVar.f17906e = i10;
                view2.setTranslationY(i10);
                if (j10.f32889b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    h(viewGroup.getChildAt(i11), u0Var, aVar);
                }
            }
        }

        @NonNull
        public static WindowInsets i(@NonNull View view, @NonNull WindowInsets windowInsets) {
            if (view.getTag(R.id.tag_on_apply_window_listener) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }

        public static b j(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f32890a;
            }
            return null;
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f32908a;

        /* renamed from: b, reason: collision with root package name */
        public float f32909b;

        /* renamed from: c, reason: collision with root package name */
        public final Interpolator f32910c;

        /* renamed from: d, reason: collision with root package name */
        public final long f32911d;

        public e(int i10, DecelerateInterpolator decelerateInterpolator, long j10) {
            this.f32908a = i10;
            this.f32910c = decelerateInterpolator;
            this.f32911d = j10;
        }

        public long a() {
            return this.f32911d;
        }

        public float b() {
            Interpolator interpolator = this.f32910c;
            if (interpolator != null) {
                return interpolator.getInterpolation(this.f32909b);
            }
            return this.f32909b;
        }

        public int c() {
            return this.f32908a;
        }

        public void d(float f10) {
            this.f32909b = f10;
        }
    }

    public u0(int i10, DecelerateInterpolator decelerateInterpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f32885a = new d(i10, decelerateInterpolator, j10);
        } else {
            this.f32885a = new c(i10, decelerateInterpolator, j10);
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: e, reason: collision with root package name */
        @NonNull
        public final WindowInsetsAnimation f32903e;

        /* compiled from: WindowInsetsAnimationCompat.java */
        /* loaded from: classes.dex */
        public static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a, reason: collision with root package name */
            public final b f32904a;

            /* renamed from: b, reason: collision with root package name */
            public List<u0> f32905b;

            /* renamed from: c, reason: collision with root package name */
            public ArrayList<u0> f32906c;

            /* renamed from: d, reason: collision with root package name */
            public final HashMap<WindowInsetsAnimation, u0> f32907d;

            public a(@NonNull jc.g gVar) {
                super(gVar.f32889b);
                this.f32907d = new HashMap<>();
                this.f32904a = gVar;
            }

            @NonNull
            public final u0 a(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                u0 u0Var = this.f32907d.get(windowInsetsAnimation);
                if (u0Var == null) {
                    u0 u0Var2 = new u0(windowInsetsAnimation);
                    this.f32907d.put(windowInsetsAnimation, u0Var2);
                    return u0Var2;
                }
                return u0Var;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.f32904a;
                a(windowInsetsAnimation);
                ((jc.g) bVar).f17904c.setTranslationY(0.0f);
                this.f32907d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.f32904a;
                a(windowInsetsAnimation);
                jc.g gVar = (jc.g) bVar;
                View view = gVar.f17904c;
                int[] iArr = gVar.f17907f;
                view.getLocationOnScreen(iArr);
                gVar.f17905d = iArr[1];
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            @NonNull
            public final WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                float fraction;
                ArrayList<u0> arrayList = this.f32906c;
                if (arrayList == null) {
                    ArrayList<u0> arrayList2 = new ArrayList<>(list.size());
                    this.f32906c = arrayList2;
                    this.f32905b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                        u0 a10 = a(windowInsetsAnimation);
                        fraction = windowInsetsAnimation.getFraction();
                        a10.f32885a.d(fraction);
                        this.f32906c.add(a10);
                    } else {
                        b bVar = this.f32904a;
                        v0 i10 = v0.i(null, windowInsets);
                        bVar.a(i10, this.f32905b);
                        return i10.h();
                    }
                }
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            @NonNull
            public final WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                b bVar = this.f32904a;
                a(windowInsetsAnimation);
                a aVar = new a(bounds);
                jc.g gVar = (jc.g) bVar;
                View view = gVar.f17904c;
                int[] iArr = gVar.f17907f;
                view.getLocationOnScreen(iArr);
                int i10 = gVar.f17905d - iArr[1];
                gVar.f17906e = i10;
                view.setTranslationY(i10);
                return d.e(aVar);
            }
        }

        public d(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f32903e = windowInsetsAnimation;
        }

        @NonNull
        public static WindowInsetsAnimation.Bounds e(@NonNull a aVar) {
            return new WindowInsetsAnimation.Bounds(aVar.f32886a.d(), aVar.f32887b.d());
        }

        @Override // v0.u0.e
        public final long a() {
            long durationMillis;
            durationMillis = this.f32903e.getDurationMillis();
            return durationMillis;
        }

        @Override // v0.u0.e
        public final float b() {
            float interpolatedFraction;
            interpolatedFraction = this.f32903e.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // v0.u0.e
        public final int c() {
            int typeMask;
            typeMask = this.f32903e.getTypeMask();
            return typeMask;
        }

        @Override // v0.u0.e
        public final void d(float f10) {
            this.f32903e.setFraction(f10);
        }

        public d(int i10, DecelerateInterpolator decelerateInterpolator, long j10) {
            this(new WindowInsetsAnimation(i10, decelerateInterpolator, j10));
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final m0.b f32886a;

        /* renamed from: b, reason: collision with root package name */
        public final m0.b f32887b;

        public a(@NonNull m0.b bVar, @NonNull m0.b bVar2) {
            this.f32886a = bVar;
            this.f32887b = bVar2;
        }

        public final String toString() {
            return "Bounds{lower=" + this.f32886a + " upper=" + this.f32887b + "}";
        }

        public a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            Insets lowerBound;
            Insets upperBound;
            lowerBound = bounds.getLowerBound();
            this.f32886a = m0.b.c(lowerBound);
            upperBound = bounds.getUpperBound();
            this.f32887b = m0.b.c(upperBound);
        }
    }

    public u0(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f32885a = new d(windowInsetsAnimation);
        }
    }
}
