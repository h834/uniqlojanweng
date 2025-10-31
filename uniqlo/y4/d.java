package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ChangeClipBounds.java */
/* loaded from: classes.dex */
public final class d extends w {
    public static final String[] H = {"android:clipBounds:clip"};

    /* compiled from: ChangeClipBounds.java */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f36537a;

        public a(View view) {
            this.f36537a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.f.c(this.f36537a, null);
        }
    }

    public final void L(c0 c0Var) {
        View view = c0Var.f36535b;
        if (view.getVisibility() == 8) {
            return;
        }
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        Rect a10 = e0.f.a(view);
        HashMap hashMap = c0Var.f36534a;
        hashMap.put("android:clipBounds:clip", a10);
        if (a10 == null) {
            hashMap.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // y4.w
    public final void e(@NonNull c0 c0Var) {
        L(c0Var);
    }

    @Override // y4.w
    public final void i(@NonNull c0 c0Var) {
        L(c0Var);
    }

    @Override // y4.w
    public final Animator m(@NonNull ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        boolean z10;
        if (c0Var != null && c0Var2 != null) {
            HashMap hashMap = c0Var.f36534a;
            if (hashMap.containsKey("android:clipBounds:clip")) {
                HashMap hashMap2 = c0Var2.f36534a;
                if (hashMap2.containsKey("android:clipBounds:clip")) {
                    Rect rect = (Rect) hashMap.get("android:clipBounds:clip");
                    Rect rect2 = (Rect) hashMap2.get("android:clipBounds:clip");
                    if (rect2 == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rect == null && rect2 == null) {
                        return null;
                    }
                    if (rect == null) {
                        rect = (Rect) hashMap.get("android:clipBounds:bounds");
                    } else if (rect2 == null) {
                        rect2 = (Rect) hashMap2.get("android:clipBounds:bounds");
                    }
                    if (rect.equals(rect2)) {
                        return null;
                    }
                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                    View view = c0Var2.f36535b;
                    e0.f.c(view, rect);
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(view, f0.f36568c, new u(new Rect()), rect, rect2);
                    if (z10) {
                        ofObject.addListener(new a(view));
                    }
                    return ofObject;
                }
            }
        }
        return null;
    }

    @Override // y4.w
    @NonNull
    public final String[] s() {
        return H;
    }
}
