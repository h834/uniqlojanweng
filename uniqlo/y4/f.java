package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import y4.e;

/* compiled from: ChangeTransform.java */
/* loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f36559a;

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f36560b = new Matrix();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f36561c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f36562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f36563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e.C0529e f36564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e.d f36565g;
    public final /* synthetic */ e h;

    public f(e eVar, boolean z10, Matrix matrix, View view, e.C0529e c0529e, e.d dVar) {
        this.h = eVar;
        this.f36561c = z10;
        this.f36562d = matrix;
        this.f36563e = view;
        this.f36564f = c0529e;
        this.f36565g = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f36559a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z10 = this.f36559a;
        e.C0529e c0529e = this.f36564f;
        View view = this.f36563e;
        if (!z10) {
            if (this.f36561c && this.h.H) {
                Matrix matrix = this.f36560b;
                matrix.set(this.f36562d);
                view.setTag(R.id.transition_transform, matrix);
                c0529e.getClass();
                String[] strArr = e.K;
                view.setTranslationX(c0529e.f36549a);
                view.setTranslationY(c0529e.f36550b);
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                e0.i.w(view, c0529e.f36551c);
                view.setScaleX(c0529e.f36552d);
                view.setScaleY(c0529e.f36553e);
                view.setRotationX(c0529e.f36554f);
                view.setRotationY(c0529e.f36555g);
                view.setRotation(c0529e.h);
            } else {
                view.setTag(R.id.transition_transform, null);
                view.setTag(R.id.parent_matrix, null);
            }
        }
        f0.f36566a.e(view, null);
        c0529e.getClass();
        String[] strArr2 = e.K;
        view.setTranslationX(c0529e.f36549a);
        view.setTranslationY(c0529e.f36550b);
        WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
        e0.i.w(view, c0529e.f36551c);
        view.setScaleX(c0529e.f36552d);
        view.setScaleY(c0529e.f36553e);
        view.setRotationX(c0529e.f36554f);
        view.setRotationY(c0529e.f36555g);
        view.setRotation(c0529e.h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        Matrix matrix = this.f36565g.f36544a;
        Matrix matrix2 = this.f36560b;
        matrix2.set(matrix);
        View view = this.f36563e;
        view.setTag(R.id.transition_transform, matrix2);
        e.C0529e c0529e = this.f36564f;
        c0529e.getClass();
        String[] strArr = e.K;
        view.setTranslationX(c0529e.f36549a);
        view.setTranslationY(c0529e.f36550b);
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        e0.i.w(view, c0529e.f36551c);
        view.setScaleX(c0529e.f36552d);
        view.setScaleY(c0529e.f36553e);
        view.setRotationX(c0529e.f36554f);
        view.setRotationY(c0529e.f36555g);
        view.setRotation(c0529e.h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f36563e;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        e0.i.w(view, 0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
    }
}
