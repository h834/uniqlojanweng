package aj;

import aj.q;
import aj.r;
import aj.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import cj.a;
import com.skydoves.balloon.overlay.BalloonAnchorOverlayView;
import com.skydoves.balloon.radius.RadiusLayout;
import com.skydoves.balloon.vectortext.VectorTextView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import v0.e0;
import v0.p0;
import zr.g0;

/* compiled from: Balloon.kt */
/* loaded from: classes2.dex */
public final class h implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f1031a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f1032b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final bj.a f1033c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final PopupWindow f1034d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final PopupWindow f1035e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1036f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1037i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final yr.d f1038p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final yr.d f1039q;

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public final int A;
        public float B;
        public float C;
        public View D;
        public Integer E;
        public boolean F;
        public final boolean G;
        public long H;
        public androidx.lifecycle.r I;
        public final int J;
        public final int K;

        @NotNull
        public n L;

        @NotNull
        public final ej.a M;
        public final long N;

        @NotNull
        public final p O;
        public final int P;
        public final boolean Q;
        public final int R;
        public boolean S;
        public final boolean T;
        public final boolean U;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f1040a;

        /* renamed from: b, reason: collision with root package name */
        public int f1041b;

        /* renamed from: c, reason: collision with root package name */
        public int f1042c;

        /* renamed from: d, reason: collision with root package name */
        public int f1043d;

        /* renamed from: e, reason: collision with root package name */
        public int f1044e;

        /* renamed from: f, reason: collision with root package name */
        public int f1045f;

        /* renamed from: g, reason: collision with root package name */
        public int f1046g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public final int f1047i;

        /* renamed from: j, reason: collision with root package name */
        public int f1048j;

        /* renamed from: k, reason: collision with root package name */
        public float f1049k;

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        public aj.c f1050l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        public aj.b f1051m;

        /* renamed from: n, reason: collision with root package name */
        @NotNull
        public aj.a f1052n;

        /* renamed from: o, reason: collision with root package name */
        public int f1053o;

        /* renamed from: p, reason: collision with root package name */
        public final float f1054p;

        /* renamed from: q, reason: collision with root package name */
        public int f1055q;

        /* renamed from: r, reason: collision with root package name */
        public float f1056r;

        /* renamed from: s, reason: collision with root package name */
        @NotNull
        public final String f1057s;

        /* renamed from: t, reason: collision with root package name */
        public final int f1058t;
        public final float u;

        /* renamed from: v, reason: collision with root package name */
        public final int f1059v;

        /* renamed from: w, reason: collision with root package name */
        @NotNull
        public final s f1060w;

        /* renamed from: x, reason: collision with root package name */
        public final int f1061x;

        /* renamed from: y, reason: collision with root package name */
        public final int f1062y;

        /* renamed from: z, reason: collision with root package name */
        public final int f1063z;

        public a(@NotNull Context context) {
            boolean z10;
            Intrinsics.checkNotNullParameter(context, "context");
            this.f1040a = context;
            this.f1041b = Integer.MIN_VALUE;
            this.f1043d = new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels).x;
            this.f1044e = Integer.MIN_VALUE;
            this.h = true;
            this.f1047i = Integer.MIN_VALUE;
            this.f1048j = a0.a.c(1, 12);
            this.f1049k = 0.5f;
            this.f1050l = aj.c.ALIGN_BALLOON;
            this.f1051m = aj.b.ALIGN_ANCHOR;
            this.f1052n = aj.a.BOTTOM;
            this.f1054p = 2.5f;
            this.f1055q = -16777216;
            this.f1056r = TypedValue.applyDimension(1, 5.0f, Resources.getSystem().getDisplayMetrics());
            this.f1057s = "";
            this.f1058t = -1;
            this.u = 12.0f;
            this.f1059v = 17;
            this.f1060w = s.START;
            float f10 = 28;
            this.f1061x = a0.a.c(1, f10);
            this.f1062y = a0.a.c(1, f10);
            this.f1063z = a0.a.c(1, 8);
            this.A = Integer.MIN_VALUE;
            this.B = 1.0f;
            this.C = TypedValue.applyDimension(1, 2.0f, Resources.getSystem().getDisplayMetrics());
            ej.c cVar = ej.c.f12989a;
            this.F = true;
            this.G = true;
            this.H = -1L;
            this.J = Integer.MIN_VALUE;
            this.K = Integer.MIN_VALUE;
            this.L = n.FADE;
            this.M = ej.a.FADE;
            this.N = 500L;
            this.O = p.NONE;
            this.P = Integer.MIN_VALUE;
            if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.Q = z10;
            this.R = z10 ? -1 : 1;
            this.S = true;
            this.T = true;
            this.U = true;
        }

        @NotNull
        public final void a(@NotNull aj.a value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f1052n = value;
        }

        @NotNull
        public final void b(int i10) {
            int i11 = Integer.MIN_VALUE;
            if (i10 != Integer.MIN_VALUE) {
                i11 = a0.a.c(1, i10);
            }
            this.f1048j = i11;
        }

        @NotNull
        public final void c(@NotNull n value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.L = value;
            if (value == n.CIRCULAR) {
                this.S = false;
            }
        }

        @NotNull
        public final void d(float f10) {
            this.f1056r = TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
        }

        @NotNull
        public final void e() {
            this.f1044e = a0.a.c(1, Integer.MIN_VALUE);
        }

        @NotNull
        public final void f(int i10) {
            this.f1043d = a0.a.c(1, i10);
        }

        @NotNull
        public final void g() {
            this.f1041b = a0.a.c(1, Integer.MIN_VALUE);
        }
    }

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public static abstract class b {
        @NotNull
        public abstract h a(@NotNull Context context, androidx.lifecycle.r rVar);
    }

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1064a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1065b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f1066c;

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f1067d;

        /* renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f1068e;

        static {
            int[] iArr = new int[aj.a.values().length];
            try {
                iArr[aj.a.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[aj.a.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[aj.a.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[aj.a.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1064a = iArr;
            int[] iArr2 = new int[aj.c.values().length];
            try {
                iArr2[aj.c.ALIGN_BALLOON.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[aj.c.ALIGN_ANCHOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f1065b = iArr2;
            int[] iArr3 = new int[n.values().length];
            try {
                iArr3[n.ELASTIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[n.CIRCULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[n.FADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[n.OVERSHOOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[n.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            f1066c = iArr3;
            int[] iArr4 = new int[ej.a.values().length];
            try {
                iArr4[ej.a.FADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            f1067d = iArr4;
            int[] iArr5 = new int[p.values().length];
            try {
                iArr5[p.HEARTBEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[p.SHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[p.BREATH.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[p.ROTATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            f1068e = iArr5;
            int[] iArr6 = new int[o.values().length];
            try {
                iArr6[o.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[o.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[o.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[o.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            int[] iArr7 = new int[m.values().length];
            try {
                iArr7[m.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[m.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr7[m.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr7[m.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<aj.d> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final aj.d invoke() {
            return new aj.d(h.this);
        }
    }

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<q> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q invoke() {
            q.a aVar = q.f1099a;
            Context context = h.this.f1031a;
            Intrinsics.checkNotNullParameter(context, "context");
            q qVar = q.f1100b;
            if (qVar == null) {
                synchronized (aVar) {
                    qVar = q.f1100b;
                    if (qVar == null) {
                        qVar = new q();
                        q.f1100b = qVar;
                        Intrinsics.checkNotNullExpressionValue(context.getSharedPreferences("com.skydoves.balloon", 0), "context.getSharedPrefere…n\", Context.MODE_PRIVATE)");
                    }
                }
            }
            return qVar;
        }
    }

    /* compiled from: ViewExtension.kt */
    /* loaded from: classes2.dex */
    public static final class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f1071a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f1072b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function0 f1073c;

        /* compiled from: ViewExtension.kt */
        /* loaded from: classes2.dex */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Function0 f1074a;

            public a(Function0 function0) {
                this.f1074a = function0;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.f1074a.invoke();
            }
        }

        public f(View view, long j10, g gVar) {
            this.f1071a = view;
            this.f1072b = j10;
            this.f1073c = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f1071a;
            if (view.isAttachedToWindow()) {
                Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getRight() + view.getLeft()) / 2, (view.getBottom() + view.getTop()) / 2, Math.max(view.getWidth(), view.getHeight()), 0.0f);
                createCircularReveal.setDuration(this.f1072b);
                createCircularReveal.start();
                createCircularReveal.addListener(new a(this.f1073c));
            }
        }
    }

    /* compiled from: Balloon.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function0<Unit> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            h hVar = h.this;
            hVar.f1036f = false;
            hVar.f1034d.dismiss();
            hVar.f1035e.dismiss();
            ((Handler) hVar.f1038p.getValue()).removeCallbacks((aj.d) hVar.f1039q.getValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: Balloon.kt */
    /* renamed from: aj.h$h, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0017h extends ms.j implements Function0<Handler> {

        /* renamed from: a, reason: collision with root package name */
        public static final C0017h f1076a = new C0017h();

        public C0017h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0122, code lost:
    
        if (r6 == null) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(Context context, a aVar) {
        Unit unit;
        boolean z10;
        Integer num;
        androidx.lifecycle.k lifecycle;
        View view;
        this.f1031a = context;
        this.f1032b = aVar;
        View inflate = LayoutInflater.from(context).inflate(R.layout.balloon_layout_body, (ViewGroup) null, false);
        FrameLayout frameLayout = (FrameLayout) inflate;
        int i10 = R.id.balloon_arrow;
        AppCompatImageView appCompatImageView = (AppCompatImageView) t.M(inflate, R.id.balloon_arrow);
        if (appCompatImageView != null) {
            i10 = R.id.balloon_card;
            RadiusLayout radiusLayout = (RadiusLayout) t.M(inflate, R.id.balloon_card);
            if (radiusLayout != null) {
                i10 = R.id.balloon_content;
                FrameLayout frameLayout2 = (FrameLayout) t.M(inflate, R.id.balloon_content);
                if (frameLayout2 != null) {
                    i10 = R.id.balloon_text;
                    VectorTextView initializeText$lambda$21 = (VectorTextView) t.M(inflate, R.id.balloon_text);
                    if (initializeText$lambda$21 != null) {
                        i10 = R.id.balloon_wrapper;
                        FrameLayout frameLayout3 = (FrameLayout) t.M(inflate, R.id.balloon_wrapper);
                        if (frameLayout3 != null) {
                            bj.a aVar2 = new bj.a(frameLayout, frameLayout, appCompatImageView, radiusLayout, frameLayout2, initializeText$lambda$21, frameLayout3);
                            Intrinsics.checkNotNullExpressionValue(aVar2, "inflate(LayoutInflater.from(context), null, false)");
                            this.f1033c = aVar2;
                            View inflate2 = LayoutInflater.from(context).inflate(R.layout.balloon_layout_overlay, (ViewGroup) null, false);
                            if (inflate2 != null) {
                                BalloonAnchorOverlayView balloonAnchorOverlayView = (BalloonAnchorOverlayView) inflate2;
                                Intrinsics.checkNotNullExpressionValue(new bj.b(balloonAnchorOverlayView, balloonAnchorOverlayView), "inflate(LayoutInflater.from(context), null, false)");
                                PopupWindow popupWindow = new PopupWindow(frameLayout, -2, -2);
                                this.f1034d = popupWindow;
                                this.f1035e = new PopupWindow(balloonAnchorOverlayView, -1, -1);
                                aVar.getClass();
                                yr.f fVar = yr.f.NONE;
                                this.f1038p = yr.e.b(fVar, C0017h.f1076a);
                                this.f1039q = yr.e.b(fVar, new d());
                                yr.e.b(fVar, new e());
                                radiusLayout.setAlpha(aVar.B);
                                radiusLayout.setRadius(aVar.f1056r);
                                float f10 = aVar.C;
                                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                                e0.i.s(radiusLayout, f10);
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setColor(aVar.f1055q);
                                gradientDrawable.setCornerRadius(aVar.f1056r);
                                radiusLayout.setBackground(gradientDrawable);
                                radiusLayout.setPadding(0, 0, 0, 0);
                                ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
                                Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, aVar.f1046g, aVar.f1045f, 0);
                                popupWindow.setOutsideTouchable(true);
                                popupWindow.setFocusable(aVar.S);
                                popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                                popupWindow.setElevation(aVar.C);
                                popupWindow.setAttachedInDecor(aVar.U);
                                if (r()) {
                                    Integer num2 = aVar.E;
                                    if (num2 != null) {
                                        view = LayoutInflater.from(context).inflate(num2.intValue(), (ViewGroup) radiusLayout, false);
                                    }
                                    view = aVar.D;
                                    if (view == null) {
                                        throw new IllegalArgumentException("The custom layout is null.");
                                    }
                                    ViewParent parent = view.getParent();
                                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                    if (viewGroup != null) {
                                        viewGroup.removeView(view);
                                    }
                                    radiusLayout.removeAllViews();
                                    radiusLayout.addView(view);
                                    Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
                                    w(radiusLayout);
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(initializeText$lambda$21, "initializeIcon$lambda$18");
                                    Context context2 = initializeText$lambda$21.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                                    r.a aVar3 = new r.a(context2);
                                    aVar3.f1108a = null;
                                    aVar3.f1110c = aVar.f1061x;
                                    aVar3.f1111d = aVar.f1062y;
                                    aVar3.f1113f = aVar.A;
                                    aVar3.f1112e = aVar.f1063z;
                                    s value = aVar.f1060w;
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    aVar3.f1109b = value;
                                    r iconForm = new r(aVar3);
                                    Intrinsics.checkNotNullParameter(initializeText$lambda$21, "<this>");
                                    Intrinsics.checkNotNullParameter(iconForm, "iconForm");
                                    Drawable drawable = iconForm.f1101a;
                                    if (drawable != null) {
                                        String str = iconForm.f1107g;
                                        Integer valueOf = Integer.valueOf(iconForm.f1106f);
                                        if (valueOf.intValue() != Integer.MIN_VALUE) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (Boolean.valueOf(z10).booleanValue()) {
                                            num = valueOf;
                                        } else {
                                            num = null;
                                        }
                                        fj.a aVar4 = new fj.a(null, null, null, null, str, Integer.valueOf(iconForm.f1105e), Integer.valueOf(iconForm.f1103c), Integer.valueOf(iconForm.f1104d), null, num, null, null, null, 238079);
                                        int i11 = a.C0088a.f7440a[iconForm.f1102b.ordinal()];
                                        if (i11 != 1) {
                                            if (i11 != 2) {
                                                if (i11 != 3) {
                                                    if (i11 == 4) {
                                                        aVar4.f13993f = drawable;
                                                        aVar4.f13989b = null;
                                                    }
                                                } else {
                                                    aVar4.f13994g = drawable;
                                                    aVar4.f13990c = null;
                                                }
                                            } else {
                                                aVar4.h = drawable;
                                                aVar4.f13991d = null;
                                            }
                                        } else {
                                            aVar4.f13992e = drawable;
                                            aVar4.f13988a = null;
                                        }
                                        initializeText$lambda$21.setDrawableTextViewParams(aVar4);
                                    }
                                    fj.a aVar5 = initializeText$lambda$21.f10617i;
                                    if (aVar5 != null) {
                                        aVar5.f13995i = aVar.Q;
                                        cj.a.a(initializeText$lambda$21, aVar5);
                                    }
                                    Intrinsics.checkNotNullExpressionValue(initializeText$lambda$21, "initializeText$lambda$21");
                                    Context context3 = initializeText$lambda$21.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                                    u.a aVar6 = new u.a(context3);
                                    String value2 = aVar.f1057s;
                                    Intrinsics.checkNotNullParameter(value2, "value");
                                    aVar6.f1139a = value2;
                                    aVar6.f1140b = aVar.u;
                                    aVar6.f1141c = aVar.f1058t;
                                    aVar6.f1142d = false;
                                    aVar6.h = aVar.f1059v;
                                    aVar6.f1143e = 0;
                                    aVar6.f1144f = null;
                                    aVar6.f1145g = null;
                                    initializeText$lambda$21.setMovementMethod(null);
                                    u textForm = new u(aVar6);
                                    Intrinsics.checkNotNullParameter(initializeText$lambda$21, "<this>");
                                    Intrinsics.checkNotNullParameter(textForm, "textForm");
                                    boolean z11 = textForm.f1135d;
                                    CharSequence charSequence = textForm.f1132a;
                                    if (z11) {
                                        charSequence = Html.fromHtml(charSequence.toString(), 0);
                                    } else if (z11) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    initializeText$lambda$21.setText(charSequence);
                                    initializeText$lambda$21.setTextSize(textForm.f1133b);
                                    initializeText$lambda$21.setGravity(textForm.h);
                                    initializeText$lambda$21.setTextColor(textForm.f1134c);
                                    Float f11 = textForm.f1138g;
                                    if (f11 != null) {
                                        initializeText$lambda$21.setLineSpacing(f11.floatValue(), 1.0f);
                                    }
                                    Typeface typeface = textForm.f1137f;
                                    if (typeface != null) {
                                        initializeText$lambda$21.setTypeface(typeface);
                                        unit = Unit.f21786a;
                                    } else {
                                        unit = null;
                                    }
                                    if (unit == null) {
                                        initializeText$lambda$21.setTypeface(initializeText$lambda$21.getTypeface(), textForm.f1136e);
                                    }
                                    Intrinsics.checkNotNullExpressionValue(initializeText$lambda$21, "this");
                                    Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
                                    t(initializeText$lambda$21, radiusLayout);
                                }
                                s();
                                Object obj = null;
                                frameLayout3.setOnClickListener(new gd.h(1, obj, this));
                                popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: aj.f
                                    @Override // android.widget.PopupWindow.OnDismissListener
                                    public final void onDismiss() {
                                        h this$0 = h.this;
                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                        FrameLayout frameLayout4 = this$0.f1033c.f6829b;
                                        Animation animation = frameLayout4.getAnimation();
                                        if (animation != null) {
                                            Intrinsics.checkNotNullExpressionValue(animation, "animation");
                                            animation.cancel();
                                            animation.reset();
                                        }
                                        frameLayout4.clearAnimation();
                                        this$0.j();
                                    }
                                });
                                popupWindow.setTouchInterceptor(new i(this));
                                balloonAnchorOverlayView.setOnClickListener(new aj.e(0, obj, this));
                                Intrinsics.checkNotNullExpressionValue(frameLayout, "binding.root");
                                g(frameLayout);
                                androidx.lifecycle.r rVar = aVar.I;
                                if (rVar == null && (context instanceof androidx.lifecycle.r)) {
                                    androidx.lifecycle.r rVar2 = (androidx.lifecycle.r) context;
                                    aVar.I = rVar2;
                                    rVar2.getLifecycle().a(this);
                                    return;
                                } else {
                                    if (rVar != null && (lifecycle = rVar.getLifecycle()) != null) {
                                        lifecycle.a(this);
                                        return;
                                    }
                                    return;
                                }
                            }
                            throw new NullPointerException("rootView");
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public static final void a(h hVar) {
        a aVar = hVar.f1032b;
        int i10 = aVar.J;
        PopupWindow popupWindow = hVar.f1034d;
        if (i10 == Integer.MIN_VALUE) {
            int i11 = c.f1066c[aVar.L.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                popupWindow.setAnimationStyle(R.style.Balloon_Normal_Anim);
                                return;
                            }
                            return;
                        }
                        popupWindow.setAnimationStyle(R.style.Balloon_Overshoot_Anim);
                        return;
                    }
                    popupWindow.setAnimationStyle(R.style.Balloon_Fade_Anim);
                    return;
                }
                final View contentView = popupWindow.getContentView();
                Intrinsics.checkNotNullExpressionValue(contentView, "bodyWindow.contentView");
                Intrinsics.checkNotNullParameter(contentView, "<this>");
                contentView.setVisibility(4);
                final long j10 = aVar.N;
                contentView.post(new Runnable() { // from class: cj.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        View this_circularRevealed = contentView;
                        Intrinsics.checkNotNullParameter(this_circularRevealed, "$this_circularRevealed");
                        if (this_circularRevealed.isAttachedToWindow()) {
                            this_circularRevealed.setVisibility(0);
                            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(this_circularRevealed, (this_circularRevealed.getRight() + this_circularRevealed.getLeft()) / 2, (this_circularRevealed.getBottom() + this_circularRevealed.getTop()) / 2, 0.0f, Math.max(this_circularRevealed.getWidth(), this_circularRevealed.getHeight()));
                            createCircularReveal.setDuration(j10);
                            createCircularReveal.start();
                        }
                    }
                });
                popupWindow.setAnimationStyle(R.style.Balloon_Normal_Dispose_Anim);
                return;
            }
            popupWindow.setAnimationStyle(R.style.Balloon_Elastic_Anim);
            return;
        }
        popupWindow.setAnimationStyle(i10);
    }

    public static final void d(h hVar) {
        a aVar = hVar.f1032b;
        int i10 = aVar.K;
        PopupWindow popupWindow = hVar.f1035e;
        if (i10 == Integer.MIN_VALUE) {
            if (c.f1067d[aVar.M.ordinal()] == 1) {
                popupWindow.setAnimationStyle(R.style.Balloon_Fade_Anim);
                return;
            } else {
                popupWindow.setAnimationStyle(R.style.Balloon_Normal_Anim);
                return;
            }
        }
        popupWindow.setAnimationStyle(aVar.J);
    }

    public static final void e(h hVar, View view) {
        bj.a aVar = hVar.f1033c;
        AppCompatImageView appCompatImageView = aVar.f6830c;
        a aVar2 = hVar.f1032b;
        int i10 = aVar2.f1048j;
        appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(i10, i10));
        appCompatImageView.setAlpha(aVar2.B);
        appCompatImageView.setPadding(0, aVar2.f1053o, 0, 0);
        int i11 = aVar2.f1047i;
        if (i11 != Integer.MIN_VALUE) {
            z0.e.c(appCompatImageView, ColorStateList.valueOf(i11));
        } else {
            z0.e.c(appCompatImageView, ColorStateList.valueOf(aVar2.f1055q));
        }
        appCompatImageView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        aVar.f6831d.post(new m2.b(3, hVar, view, appCompatImageView));
    }

    public static void g(ViewGroup viewGroup) {
        viewGroup.setFitsSystemWindows(false);
        IntRange c10 = kotlin.ranges.f.c(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(zr.q.i(c10));
        Iterator<Integer> it = c10.iterator();
        while (((ss.b) it).f31349c) {
            arrayList.add(viewGroup.getChildAt(((g0) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            view.setFitsSystemWindows(false);
            if (view instanceof ViewGroup) {
                g((ViewGroup) view);
            }
        }
    }

    public static void u(h hVar, View anchor) {
        hVar.getClass();
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        View[] viewArr = {anchor};
        if (hVar.i(anchor)) {
            anchor.post(new j(hVar, anchor, viewArr, hVar, anchor, 0, 0));
        } else {
            hVar.f1032b.getClass();
        }
    }

    public static void v(h hVar, View anchor) {
        hVar.getClass();
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        View[] viewArr = {anchor};
        if (hVar.i(anchor)) {
            anchor.post(new l(hVar, anchor, viewArr, hVar, anchor, 0, 0));
        } else {
            hVar.f1032b.getClass();
        }
    }

    @Override // androidx.lifecycle.d
    public final void h(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f1032b.getClass();
    }

    public final boolean i(View view) {
        boolean z10;
        if (this.f1036f || this.f1037i) {
            return false;
        }
        Context context = this.f1031a;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || this.f1034d.getContentView().getParent() != null) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (!e0.g.b(view)) {
            return false;
        }
        return true;
    }

    public final void j() {
        if (this.f1036f) {
            g gVar = new g();
            a aVar = this.f1032b;
            if (aVar.L == n.CIRCULAR) {
                View contentView = this.f1034d.getContentView();
                Intrinsics.checkNotNullExpressionValue(contentView, "this.bodyWindow.contentView");
                contentView.post(new f(contentView, aVar.N, gVar));
                return;
            }
            gVar.invoke();
        }
    }

    public final float k(View view) {
        FrameLayout frameLayout = this.f1033c.f6832e;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "binding.balloonContent");
        int i10 = mp.t.s(frameLayout).x;
        int i11 = mp.t.s(view).x;
        a aVar = this.f1032b;
        float f10 = 0;
        float f11 = (aVar.f1048j * aVar.f1054p) + f10;
        float q10 = ((q() - f11) - aVar.f1045f) - f10;
        int i12 = c.f1065b[aVar.f1050l.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                if (view.getWidth() + i11 >= i10) {
                    if (q() + i10 >= i11) {
                        float width = (((view.getWidth() * aVar.f1049k) + i11) - i10) - (aVar.f1048j * 0.5f);
                        if (width > aVar.f1048j * 2) {
                            if (width <= q() - (aVar.f1048j * 2)) {
                                return width;
                            }
                        } else {
                            return f11;
                        }
                    }
                    return q10;
                }
                return f11;
            }
            throw new NoWhenBranchMatchedException();
        }
        return (r0.f6834i.getWidth() * aVar.f1049k) - (aVar.f1048j * 0.5f);
    }

    public final float m(View view) {
        int i10;
        a aVar = this.f1032b;
        boolean z10 = aVar.T;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        Context context = view.getContext();
        if ((context instanceof Activity) && z10) {
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            i10 = rect.top;
        } else {
            i10 = 0;
        }
        FrameLayout frameLayout = this.f1033c.f6832e;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "binding.balloonContent");
        int i11 = mp.t.s(frameLayout).y - i10;
        int i12 = mp.t.s(view).y - i10;
        float f10 = 0;
        float f11 = (aVar.f1048j * aVar.f1054p) + f10;
        float o10 = ((o() - f11) - aVar.f1046g) - f10;
        int i13 = aVar.f1048j / 2;
        int i14 = c.f1065b[aVar.f1050l.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                if (view.getHeight() + i12 >= i11) {
                    if (o() + i11 >= i12) {
                        float height = (((view.getHeight() * aVar.f1049k) + i12) - i11) - i13;
                        if (height > aVar.f1048j * 2) {
                            if (height <= o() - (aVar.f1048j * 2)) {
                                return height;
                            }
                        } else {
                            return f11;
                        }
                    }
                    return o10;
                }
                return f11;
            }
            throw new NoWhenBranchMatchedException();
        }
        return (r2.f6834i.getHeight() * aVar.f1049k) - i13;
    }

    @Override // androidx.lifecycle.d
    public final void n(@NotNull androidx.lifecycle.r owner) {
        androidx.lifecycle.k lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f1037i = true;
        this.f1035e.dismiss();
        this.f1034d.dismiss();
        androidx.lifecycle.r rVar = this.f1032b.I;
        if (rVar != null && (lifecycle = rVar.getLifecycle()) != null) {
            lifecycle.c(this);
        }
    }

    public final int o() {
        int i10 = this.f1032b.f1044e;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return this.f1033c.f6828a.getMeasuredHeight();
    }

    public final int q() {
        int i10 = new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels).x;
        a aVar = this.f1032b;
        aVar.getClass();
        aVar.getClass();
        aVar.getClass();
        int i11 = aVar.f1041b;
        if (i11 != Integer.MIN_VALUE) {
            if (i11 <= i10) {
                return i11;
            }
            return i10;
        }
        return kotlin.ranges.f.a(this.f1033c.f6828a.getMeasuredWidth(), aVar.f1042c, aVar.f1043d);
    }

    public final boolean r() {
        a aVar = this.f1032b;
        if (aVar.E == null && aVar.D == null) {
            return false;
        }
        return true;
    }

    public final void s() {
        int i10;
        int i11;
        a aVar = this.f1032b;
        int i12 = aVar.f1048j - 1;
        int i13 = (int) aVar.C;
        FrameLayout frameLayout = this.f1033c.f6832e;
        int i14 = c.f1064a[aVar.f1052n.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 != 3) {
                    if (i14 == 4) {
                        frameLayout.setPadding(i12, i13, i12, i13);
                        return;
                    }
                    return;
                }
                frameLayout.setPadding(i12, i13, i12, i13);
                return;
            }
            if (i12 < i13) {
                i11 = i13;
            } else {
                i11 = i12;
            }
            frameLayout.setPadding(i13, i12, i13, i11);
            return;
        }
        if (i12 < i13) {
            i10 = i13;
        } else {
            i10 = i12;
        }
        frameLayout.setPadding(i13, i12, i13, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(TextView textView, View view) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int compoundPaddingStart;
        int compoundPaddingEnd;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int measureText = (int) textView.getPaint().measureText(textView.getText().toString());
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "compoundDrawablesRelative");
        Intrinsics.checkNotNullParameter(compoundDrawablesRelative, "<this>");
        boolean z11 = true;
        if (compoundDrawablesRelative[0] == null && compoundDrawablesRelative[2] == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative2, "compoundDrawablesRelative");
            Intrinsics.checkNotNullParameter(compoundDrawablesRelative2, "<this>");
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable != null) {
                i18 = drawable.getIntrinsicHeight();
            } else {
                i18 = 0;
            }
            Drawable drawable2 = compoundDrawablesRelative2[2];
            if (drawable2 != null) {
                i19 = drawable2.getIntrinsicHeight();
            } else {
                i19 = 0;
            }
            if (i18 < i19) {
                i18 = i19;
            }
            textView.setMinHeight(i18);
            Drawable[] compoundDrawablesRelative3 = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative3, "compoundDrawablesRelative");
            Intrinsics.checkNotNullParameter(compoundDrawablesRelative3, "<this>");
            Drawable drawable3 = compoundDrawablesRelative3[0];
            if (drawable3 != null) {
                i20 = drawable3.getIntrinsicWidth();
            } else {
                i20 = 0;
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            if (drawable4 != null) {
                i21 = drawable4.getIntrinsicWidth();
            } else {
                i21 = 0;
            }
            i14 = i21 + i20;
            compoundPaddingStart = textView.getCompoundPaddingStart();
            compoundPaddingEnd = textView.getCompoundPaddingEnd();
        } else {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            Intrinsics.checkNotNullExpressionValue(compoundDrawables, "compoundDrawables");
            Intrinsics.checkNotNullParameter(compoundDrawables, "<this>");
            if (compoundDrawables[0] == null && compoundDrawables[2] == null) {
                z11 = false;
            }
            if (z11) {
                Drawable[] compoundDrawables2 = textView.getCompoundDrawables();
                Intrinsics.checkNotNullExpressionValue(compoundDrawables2, "compoundDrawables");
                Intrinsics.checkNotNullParameter(compoundDrawables2, "<this>");
                Drawable drawable5 = compoundDrawables2[0];
                if (drawable5 != null) {
                    i10 = drawable5.getIntrinsicHeight();
                } else {
                    i10 = 0;
                }
                Drawable drawable6 = compoundDrawables2[2];
                if (drawable6 != null) {
                    i11 = drawable6.getIntrinsicHeight();
                } else {
                    i11 = 0;
                }
                if (i10 < i11) {
                    i10 = i11;
                }
                textView.setMinHeight(i10);
                Drawable[] compoundDrawables3 = textView.getCompoundDrawables();
                Intrinsics.checkNotNullExpressionValue(compoundDrawables3, "compoundDrawables");
                Intrinsics.checkNotNullParameter(compoundDrawables3, "<this>");
                Drawable drawable7 = compoundDrawables3[0];
                if (drawable7 != null) {
                    i12 = drawable7.getIntrinsicWidth();
                } else {
                    i12 = 0;
                }
                Drawable drawable8 = compoundDrawables3[2];
                if (drawable8 != null) {
                    i13 = drawable8.getIntrinsicWidth();
                } else {
                    i13 = 0;
                }
                i14 = i13 + i12;
                compoundPaddingStart = textView.getCompoundPaddingStart();
                compoundPaddingEnd = textView.getCompoundPaddingEnd();
            }
            int i22 = new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels).x;
            int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
            a aVar = this.f1032b;
            aVar.getClass();
            int i23 = (aVar.f1048j * 2) + aVar.f1045f + 0 + 0 + paddingRight;
            i15 = aVar.f1043d - i23;
            i16 = aVar.f1041b;
            if (i16 == Integer.MIN_VALUE && i16 <= i22) {
                i17 = i16 - i23;
            } else {
                if (measureText > i15) {
                    measureText = i15;
                }
                i17 = measureText;
            }
            textView.setMaxWidth(i17);
        }
        measureText += compoundPaddingEnd + compoundPaddingStart + i14;
        int i222 = new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels).x;
        int paddingRight2 = view.getPaddingRight() + view.getPaddingLeft();
        a aVar2 = this.f1032b;
        aVar2.getClass();
        int i232 = (aVar2.f1048j * 2) + aVar2.f1045f + 0 + 0 + paddingRight2;
        i15 = aVar2.f1043d - i232;
        i16 = aVar2.f1041b;
        if (i16 == Integer.MIN_VALUE) {
        }
        if (measureText > i15) {
        }
        i17 = measureText;
        textView.setMaxWidth(i17);
    }

    public final void w(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(index)");
            if (childAt instanceof TextView) {
                t((TextView) childAt, viewGroup);
            } else if (childAt instanceof ViewGroup) {
                w((ViewGroup) childAt);
            }
        }
    }
}
