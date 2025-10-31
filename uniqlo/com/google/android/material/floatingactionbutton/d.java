package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.uniqlo.sg.catalogue.R;
import ed.k;
import ed.o;
import java.util.ArrayList;
import java.util.Iterator;
import n0.a;
import yc.j;

/* compiled from: FloatingActionButtonImpl.java */
/* loaded from: classes2.dex */
public class d {
    public static final u1.a C = ec.a.f12769c;
    public static final int D = R.attr.motionDurationLong2;
    public static final int E = R.attr.motionEasingEmphasizedInterpolator;
    public static final int F = R.attr.motionDurationMedium1;
    public static final int G = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] H = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] I = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] J = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] K = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] L = {android.R.attr.state_enabled};
    public static final int[] M = new int[0];
    public wc.b B;

    /* renamed from: a, reason: collision with root package name */
    public k f9333a;

    /* renamed from: b, reason: collision with root package name */
    public ed.g f9334b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f9335c;

    /* renamed from: d, reason: collision with root package name */
    public wc.a f9336d;

    /* renamed from: e, reason: collision with root package name */
    public LayerDrawable f9337e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9338f;
    public float h;

    /* renamed from: i, reason: collision with root package name */
    public float f9340i;

    /* renamed from: j, reason: collision with root package name */
    public float f9341j;

    /* renamed from: k, reason: collision with root package name */
    public int f9342k;

    /* renamed from: l, reason: collision with root package name */
    public Animator f9343l;

    /* renamed from: m, reason: collision with root package name */
    public ec.h f9344m;

    /* renamed from: n, reason: collision with root package name */
    public ec.h f9345n;

    /* renamed from: o, reason: collision with root package name */
    public float f9346o;

    /* renamed from: q, reason: collision with root package name */
    public int f9348q;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f9350s;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f9351t;
    public ArrayList<f> u;

    /* renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f9352v;

    /* renamed from: w, reason: collision with root package name */
    public final dd.b f9353w;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9339g = true;

    /* renamed from: p, reason: collision with root package name */
    public float f9347p = 1.0f;

    /* renamed from: r, reason: collision with root package name */
    public int f9349r = 0;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f9354x = new Rect();

    /* renamed from: y, reason: collision with root package name */
    public final RectF f9355y = new RectF();

    /* renamed from: z, reason: collision with root package name */
    public final RectF f9356z = new RectF();
    public final Matrix A = new Matrix();

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public class a extends ec.g {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            d.this.f9347p = f10;
            float[] fArr = this.f12776a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f12777b;
            matrix2.getValues(fArr2);
            for (int i10 = 0; i10 < 9; i10++) {
                float f11 = fArr2[i10];
                float f12 = fArr[i10];
                fArr2[i10] = androidx.activity.b.a(f11, f12, f10, f12);
            }
            Matrix matrix3 = this.f12778c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f9358a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f9359b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f9360c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f9361d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f9362e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f9363f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f9364g;
        public final /* synthetic */ Matrix h;

        public b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f9358a = f10;
            this.f9359b = f11;
            this.f9360c = f12;
            this.f9361d = f13;
            this.f9362e = f14;
            this.f9363f = f15;
            this.f9364g = f16;
            this.h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            d dVar = d.this;
            dVar.f9352v.setAlpha(ec.a.a(this.f9358a, this.f9359b, 0.0f, 0.2f, floatValue));
            FloatingActionButton floatingActionButton = dVar.f9352v;
            float f10 = this.f9361d;
            float f11 = this.f9360c;
            floatingActionButton.setScaleX(((f10 - f11) * floatValue) + f11);
            FloatingActionButton floatingActionButton2 = dVar.f9352v;
            float f12 = this.f9362e;
            floatingActionButton2.setScaleY(((f10 - f12) * floatValue) + f12);
            float f13 = this.f9364g;
            float f14 = this.f9363f;
            dVar.f9347p = androidx.activity.b.a(f13, f14, floatValue, f14);
            float a10 = androidx.activity.b.a(f13, f14, floatValue, f14);
            Matrix matrix = this.h;
            dVar.a(a10, matrix);
            dVar.f9352v.setImageMatrix(matrix);
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public class c extends i {
        public c(wc.c cVar) {
            super(cVar);
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            return 0.0f;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0120d extends i {

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f9366e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0120d(wc.c cVar) {
            super(cVar);
            this.f9366e = cVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            d dVar = this.f9366e;
            return dVar.h + dVar.f9340i;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public class e extends i {

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f9367e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(wc.c cVar) {
            super(cVar);
            this.f9367e = cVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            d dVar = this.f9367e;
            return dVar.h + dVar.f9341j;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a();

        void b();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public interface g {
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public class h extends i {

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f9368e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(wc.c cVar) {
            super(cVar);
            this.f9368e = cVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            return this.f9368e.h;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes2.dex */
    public abstract class i extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public boolean f9369a;

        /* renamed from: b, reason: collision with root package name */
        public float f9370b;

        /* renamed from: c, reason: collision with root package name */
        public float f9371c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f9372d;

        public i(wc.c cVar) {
            this.f9372d = cVar;
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = (int) this.f9371c;
            ed.g gVar = this.f9372d.f9334b;
            if (gVar != null) {
                gVar.j(f10);
            }
            this.f9369a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float f10;
            boolean z10 = this.f9369a;
            d dVar = this.f9372d;
            if (!z10) {
                ed.g gVar = dVar.f9334b;
                if (gVar == null) {
                    f10 = 0.0f;
                } else {
                    f10 = gVar.f12790a.f12820n;
                }
                this.f9370b = f10;
                this.f9371c = a();
                this.f9369a = true;
            }
            float f11 = this.f9370b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f9371c - f11)) + f11);
            ed.g gVar2 = dVar.f9334b;
            if (gVar2 != null) {
                gVar2.j(animatedFraction);
            }
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.f9352v = floatingActionButton;
        this.f9353w = bVar;
        xc.g gVar = new xc.g();
        wc.c cVar = (wc.c) this;
        gVar.a(H, d(new e(cVar)));
        gVar.a(I, d(new C0120d(cVar)));
        gVar.a(J, d(new C0120d(cVar)));
        gVar.a(K, d(new C0120d(cVar)));
        gVar.a(L, d(new h(cVar)));
        gVar.a(M, d(new c(cVar)));
        this.f9346o = floatingActionButton.getRotation();
    }

    @NonNull
    public static ValueAnimator d(@NonNull i iVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(iVar);
        valueAnimator.addUpdateListener(iVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f10, @NonNull Matrix matrix) {
        matrix.reset();
        if (this.f9352v.getDrawable() != null && this.f9348q != 0) {
            RectF rectF = this.f9355y;
            RectF rectF2 = this.f9356z;
            rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
            int i10 = this.f9348q;
            rectF2.set(0.0f, 0.0f, i10, i10);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i11 = this.f9348q;
            matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
        }
    }

    @NonNull
    public final AnimatorSet b(@NonNull ec.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f9352v;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        hVar.d("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.d("scale").a(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.d("scale").a(ofFloat3);
        arrayList.add(ofFloat3);
        Matrix matrix = this.A;
        a(f12, matrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new ec.f(), new a(), new Matrix(matrix));
        hVar.d("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        ec.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f9352v;
        ofFloat.addUpdateListener(new b(floatingActionButton.getAlpha(), f10, floatingActionButton.getScaleX(), f11, floatingActionButton.getScaleY(), this.f9347p, f12, new Matrix(this.A)));
        arrayList.add(ofFloat);
        ec.b.a(animatorSet, arrayList);
        animatorSet.setDuration(j.c(floatingActionButton.getContext(), i10, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(j.d(floatingActionButton.getContext(), i11, ec.a.f12768b));
        return animatorSet;
    }

    public float e() {
        throw null;
    }

    public void f(@NonNull Rect rect) {
        float f10;
        int i10 = 0;
        if (this.f9338f) {
            i10 = Math.max((this.f9342k - this.f9352v.getSizeDimension()) / 2, 0);
        }
        if (this.f9339g) {
            f10 = e() + this.f9341j;
        } else {
            f10 = 0.0f;
        }
        int max = Math.max(i10, (int) Math.ceil(f10));
        int max2 = Math.max(i10, (int) Math.ceil(f10 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i() {
        throw null;
    }

    public void j(int[] iArr) {
        throw null;
    }

    public void k(float f10, float f11, float f12) {
        throw null;
    }

    public final void l() {
        ArrayList<f> arrayList = this.u;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void m(ColorStateList colorStateList) {
        Drawable drawable = this.f9335c;
        if (drawable != null) {
            a.b.h(drawable, cd.a.c(colorStateList));
        }
    }

    public final void n(@NonNull k kVar) {
        this.f9333a = kVar;
        ed.g gVar = this.f9334b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f9335c;
        if (obj instanceof o) {
            ((o) obj).setShapeAppearanceModel(kVar);
        }
        wc.a aVar = this.f9336d;
        if (aVar != null) {
            aVar.f34155o = kVar;
            aVar.invalidateSelf();
        }
    }

    public boolean o() {
        throw null;
    }

    public void p() {
        throw null;
    }

    public final void q() {
        Rect rect = this.f9354x;
        f(rect);
        u0.g.c(this.f9337e, "Didn't initialize content background");
        boolean o10 = o();
        dd.b bVar = this.f9353w;
        if (o10) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f9337e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f9337e;
            FloatingActionButton.b bVar2 = (FloatingActionButton.b) bVar;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                bVar2.getClass();
            }
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f9317t.set(i10, i11, i12, i13);
        int i14 = floatingActionButton.f9314q;
        floatingActionButton.setPadding(i10 + i14, i11 + i14, i12 + i14, i13 + i14);
    }
}
