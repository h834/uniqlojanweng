package com.google.android.material.transformation;

import ac.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.uniqlo.sg.catalogue.R;
import ec.e;
import ec.h;
import ec.i;
import java.util.ArrayList;
import java.util.WeakHashMap;
import pc.d;
import v0.e0;
import v0.p0;

@Deprecated
/* loaded from: classes2.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c, reason: collision with root package name */
    public final Rect f9654c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f9655d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f9656e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f9657f;

    /* renamed from: i, reason: collision with root package name */
    public float f9658i;

    /* renamed from: p, reason: collision with root package name */
    public float f9659p;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f9660a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f9661b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f9662c;

        public a(boolean z10, View view, View view2) {
            this.f9660a = z10;
            this.f9661b = view;
            this.f9662c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f9660a) {
                this.f9661b.setVisibility(4);
                View view = this.f9662c;
                view.setAlpha(1.0f);
                view.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f9660a) {
                this.f9661b.setVisibility(0);
                View view = this.f9662c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public h f9663a;

        /* renamed from: b, reason: collision with root package name */
        public g f9664b;
    }

    public FabTransformationBehavior() {
        this.f9654c = new Rect();
        this.f9655d = new RectF();
        this.f9656e = new RectF();
        this.f9657f = new int[2];
    }

    public static float C(@NonNull b bVar, @NonNull i iVar, float f10) {
        long j10 = iVar.f12781a;
        i d5 = bVar.f9663a.d("expansion");
        float interpolation = iVar.b().getInterpolation(((float) (((d5.f12781a + d5.f12782b) + 17) - j10)) / ((float) iVar.f12782b));
        LinearInterpolator linearInterpolator = ec.a.f12767a;
        return androidx.activity.b.a(0.0f, f10, interpolation, f10);
    }

    @NonNull
    public static Pair z(float f10, float f11, boolean z10, @NonNull b bVar) {
        i d5;
        i d10;
        if (f10 != 0.0f && f11 != 0.0f) {
            if ((z10 && f11 < 0.0f) || (!z10 && f11 > 0.0f)) {
                d5 = bVar.f9663a.d("translationXCurveUpwards");
                d10 = bVar.f9663a.d("translationYCurveUpwards");
            } else {
                d5 = bVar.f9663a.d("translationXCurveDownwards");
                d10 = bVar.f9663a.d("translationYCurveDownwards");
            }
        } else {
            d5 = bVar.f9663a.d("translationXLinear");
            d10 = bVar.f9663a.d("translationYLinear");
        }
        return new Pair(d5, d10);
    }

    public final float A(@NonNull View view, @NonNull View view2, @NonNull g gVar) {
        RectF rectF = this.f9655d;
        RectF rectF2 = this.f9656e;
        D(view, rectF);
        rectF.offset(this.f9658i, this.f9659p);
        D(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float B(@NonNull View view, @NonNull View view2, @NonNull g gVar) {
        RectF rectF = this.f9655d;
        RectF rectF2 = this.f9656e;
        D(view, rectF);
        rectF.offset(this.f9658i, this.f9659p);
        D(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void D(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f9657f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b E(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            if ((view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId())) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0401 A[LOOP:0: B:50:0x03ff->B:51:0x0401, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b3  */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet y(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        ObjectAnimator ofFloat;
        ArrayList arrayList;
        ObjectAnimator ofFloat2;
        ObjectAnimator ofFloat3;
        float f10;
        float f11;
        float f12;
        ArrayList arrayList2;
        boolean z12;
        ArrayList arrayList3;
        b bVar;
        AnimatorSet animatorSet;
        ArrayList arrayList4;
        int i10;
        boolean z13;
        ObjectAnimator ofInt;
        b bVar2;
        boolean z14;
        int i11;
        int size;
        int i12;
        ObjectAnimator ofFloat4;
        ObjectAnimator ofInt2;
        b E = E(view2.getContext(), z10);
        if (z10) {
            this.f9658i = view.getTranslationX();
            this.f9659p = view.getTranslationY();
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        float i13 = e0.i.i(view2) - e0.i.i(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-i13);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -i13);
        }
        E.f9663a.d("elevation").a(ofFloat);
        arrayList5.add(ofFloat);
        RectF rectF = this.f9655d;
        float A = A(view, view2, E.f9664b);
        float B = B(view, view2, E.f9664b);
        Pair z15 = z(A, B, z10, E);
        i iVar = (i) z15.first;
        i iVar2 = (i) z15.second;
        RectF rectF2 = this.f9656e;
        Rect rect = this.f9654c;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-A);
                view2.setTranslationY(-B);
            }
            arrayList = arrayList6;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float C = C(E, iVar, -A);
            float C2 = C(E, iVar2, -B);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            D(view2, rectF2);
            rectF2.offset(C, C2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            ofFloat3 = ofFloat6;
            ofFloat2 = ofFloat5;
        } else {
            arrayList = arrayList6;
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -A);
            ofFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -B);
        }
        iVar.a(ofFloat2);
        iVar2.a(ofFloat3);
        arrayList5.add(ofFloat2);
        arrayList5.add(ofFloat3);
        float width = rectF.width();
        float height = rectF.height();
        float A2 = A(view, view2, E.f9664b);
        float B2 = B(view, view2, E.f9664b);
        Pair z16 = z(A2, B2, z10, E);
        i iVar3 = (i) z16.first;
        i iVar4 = (i) z16.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (z10) {
            f10 = A2;
        } else {
            f10 = this.f9658i;
        }
        fArr[0] = f10;
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (z10) {
            f11 = B2;
        } else {
            f11 = this.f9659p;
        }
        fArr2[0] = f11;
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        iVar3.a(ofFloat7);
        iVar4.a(ofFloat8);
        arrayList5.add(ofFloat7);
        arrayList5.add(ofFloat8);
        boolean z17 = view2 instanceof d;
        if (z17 && (view instanceof ImageView)) {
            d dVar = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    ofInt2 = ObjectAnimator.ofInt(drawable, e.f12774a, 0);
                    f12 = width;
                } else {
                    f12 = width;
                    ofInt2 = ObjectAnimator.ofInt(drawable, e.f12774a, 255);
                }
                ofInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                E.f9663a.d("iconFade").a(ofInt2);
                arrayList5.add(ofInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(dVar, drawable);
                arrayList2 = arrayList;
                arrayList2.add(bVar3);
                if (z17) {
                    bVar = E;
                    z12 = z17;
                    arrayList4 = arrayList2;
                } else {
                    d dVar2 = (d) view2;
                    g gVar = E.f9664b;
                    D(view, rectF);
                    rectF.offset(this.f9658i, this.f9659p);
                    D(view2, rectF2);
                    rectF2.offset(-A(view, view2, gVar), 0.0f);
                    float centerX = rectF.centerX() - rectF2.left;
                    g gVar2 = E.f9664b;
                    D(view, rectF);
                    rectF.offset(this.f9658i, this.f9659p);
                    D(view2, rectF2);
                    rectF2.offset(0.0f, -B(view, view2, gVar2));
                    float centerY = rectF.centerY() - rectF2.top;
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    if (e0.g.c(floatingActionButton)) {
                        rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                        floatingActionButton.k(rect);
                    }
                    float width2 = rect.width() / 2.0f;
                    i d5 = E.f9663a.d("expansion");
                    if (z10) {
                        if (!z11) {
                            dVar2.setRevealInfo(new d.C0371d(centerX, centerY, width2));
                        }
                        if (z11) {
                            width2 = dVar2.getRevealInfo().f27374c;
                        }
                        double d10 = 0.0f - centerX;
                        double d11 = 0.0f - centerY;
                        z12 = z17;
                        arrayList3 = arrayList2;
                        float hypot = (float) Math.hypot(d10, d11);
                        double d12 = f12 - centerX;
                        float hypot2 = (float) Math.hypot(d12, d11);
                        double d13 = height - centerY;
                        float hypot3 = (float) Math.hypot(d12, d13);
                        float hypot4 = (float) Math.hypot(d10, d13);
                        if (hypot <= hypot2 || hypot <= hypot3 || hypot <= hypot4) {
                            if (hypot2 > hypot3 && hypot2 > hypot4) {
                                hypot = hypot2;
                            } else if (hypot3 > hypot4) {
                                hypot = hypot3;
                            } else {
                                hypot = hypot4;
                            }
                        }
                        animatorSet = pc.b.a(dVar2, centerX, centerY, hypot);
                        animatorSet.addListener(new c(dVar2));
                        long j10 = d5.f12781a;
                        int i14 = (int) centerX;
                        int i15 = (int) centerY;
                        if (j10 > 0) {
                            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i14, i15, width2, width2);
                            createCircularReveal.setStartDelay(0L);
                            createCircularReveal.setDuration(j10);
                            arrayList5.add(createCircularReveal);
                        }
                        bVar = E;
                    } else {
                        z12 = z17;
                        arrayList3 = arrayList2;
                        float f13 = dVar2.getRevealInfo().f27374c;
                        AnimatorSet a10 = pc.b.a(dVar2, centerX, centerY, width2);
                        long j11 = d5.f12781a;
                        int i16 = (int) centerX;
                        int i17 = (int) centerY;
                        if (j11 > 0) {
                            Animator createCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i16, i17, f13, f13);
                            createCircularReveal2.setStartDelay(0L);
                            createCircularReveal2.setDuration(j11);
                            arrayList5.add(createCircularReveal2);
                        }
                        b bVar4 = E;
                        w.h<String, i> hVar = bVar4.f9663a.f12779a;
                        int i18 = hVar.f33700c;
                        long j12 = 0;
                        int i19 = 0;
                        while (i19 < i18) {
                            i o10 = hVar.o(i19);
                            j12 = Math.max(j12, o10.f12781a + o10.f12782b);
                            i19++;
                            hVar = hVar;
                            i18 = i18;
                            a10 = a10;
                            bVar4 = bVar4;
                        }
                        bVar = bVar4;
                        AnimatorSet animatorSet2 = a10;
                        long j13 = d5.f12781a + d5.f12782b;
                        if (j13 < j12) {
                            Animator createCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i16, i17, width2, width2);
                            createCircularReveal3.setStartDelay(j13);
                            createCircularReveal3.setDuration(j12 - j13);
                            arrayList5.add(createCircularReveal3);
                        }
                        animatorSet = animatorSet2;
                    }
                    d5.a(animatorSet);
                    arrayList5.add(animatorSet);
                    arrayList4 = arrayList3;
                    arrayList4.add(new pc.a(dVar2));
                }
                if (z12) {
                    z13 = z10;
                    bVar2 = bVar;
                } else {
                    d dVar3 = (d) view2;
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    ColorStateList g4 = e0.i.g(view);
                    if (g4 != null) {
                        i10 = g4.getColorForState(view.getDrawableState(), g4.getDefaultColor());
                    } else {
                        i10 = 0;
                    }
                    int i20 = 16777215 & i10;
                    z13 = z10;
                    if (z13) {
                        if (!z11) {
                            dVar3.setCircularRevealScrimColor(i10);
                        }
                        ofInt = ObjectAnimator.ofInt(dVar3, d.c.f27371a, i20);
                    } else {
                        ofInt = ObjectAnimator.ofInt(dVar3, d.c.f27371a, i10);
                    }
                    ofInt.setEvaluator(ec.c.f12772a);
                    bVar2 = bVar;
                    bVar2.f9663a.d("color").a(ofInt);
                    arrayList5.add(ofInt);
                }
                z14 = view2 instanceof ViewGroup;
                if (z14) {
                    View findViewById = view2.findViewById(R.id.mtrl_child_content_container);
                    ViewGroup viewGroup = null;
                    if (findViewById != null) {
                        if (findViewById instanceof ViewGroup) {
                            viewGroup = (ViewGroup) findViewById;
                        }
                    } else if (!(view2 instanceof md.c) && !(view2 instanceof md.b)) {
                        if (z14) {
                            viewGroup = (ViewGroup) view2;
                        }
                    } else {
                        View childAt = ((ViewGroup) view2).getChildAt(0);
                        if (childAt instanceof ViewGroup) {
                            viewGroup = (ViewGroup) childAt;
                        }
                    }
                    if (viewGroup != null) {
                        if (z13) {
                            if (!z11) {
                                ec.d.f12773a.set(viewGroup, Float.valueOf(0.0f));
                            }
                            i11 = 0;
                            ofFloat4 = ObjectAnimator.ofFloat(viewGroup, ec.d.f12773a, 1.0f);
                        } else {
                            i11 = 0;
                            ofFloat4 = ObjectAnimator.ofFloat(viewGroup, ec.d.f12773a, 0.0f);
                        }
                        bVar2.f9663a.d("contentFade").a(ofFloat4);
                        arrayList5.add(ofFloat4);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        ec.b.a(animatorSet3, arrayList5);
                        animatorSet3.addListener(new a(z13, view2, view));
                        size = arrayList4.size();
                        for (i12 = i11; i12 < size; i12++) {
                            animatorSet3.addListener((Animator.AnimatorListener) arrayList4.get(i12));
                        }
                        return animatorSet3;
                    }
                }
                i11 = 0;
                AnimatorSet animatorSet32 = new AnimatorSet();
                ec.b.a(animatorSet32, arrayList5);
                animatorSet32.addListener(new a(z13, view2, view));
                size = arrayList4.size();
                while (i12 < size) {
                }
                return animatorSet32;
            }
        }
        f12 = width;
        arrayList2 = arrayList;
        if (z17) {
        }
        if (z12) {
        }
        z14 = view2 instanceof ViewGroup;
        if (z14) {
        }
        i11 = 0;
        AnimatorSet animatorSet322 = new AnimatorSet();
        ec.b.a(animatorSet322, arrayList5);
        animatorSet322.addListener(new a(z13, view2, view));
        size = arrayList4.size();
        while (i12 < size) {
        }
        return animatorSet322;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9654c = new Rect();
        this.f9655d = new RectF();
        this.f9656e = new RectF();
        this.f9657f = new int[2];
    }
}
