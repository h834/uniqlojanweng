package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;

/* compiled from: FragmentAnim.java */
/* loaded from: classes.dex */
public final class w {
    public static int a(@NonNull Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* compiled from: FragmentAnim.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f3589a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f3590b;

        public a(Animation animation) {
            this.f3589a = animation;
            this.f3590b = null;
        }

        public a(Animator animator) {
            this.f3589a = null;
            this.f3590b = animator;
        }
    }

    /* compiled from: FragmentAnim.java */
    /* loaded from: classes.dex */
    public static class b extends AnimationSet implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final ViewGroup f3591a;

        /* renamed from: b, reason: collision with root package name */
        public final View f3592b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3593c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f3594d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3595e;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f3595e = true;
            this.f3591a = viewGroup;
            this.f3592b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation) {
            this.f3595e = true;
            if (this.f3593c) {
                return !this.f3594d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f3593c = true;
                v0.x.a(this.f3591a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f3593c;
            ViewGroup viewGroup = this.f3591a;
            if (!z10 && this.f3595e) {
                this.f3595e = false;
                viewGroup.post(this);
            } else {
                viewGroup.endViewTransition(this.f3592b);
                this.f3594d = true;
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation, float f10) {
            this.f3595e = true;
            if (this.f3593c) {
                return !this.f3594d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f3593c = true;
                v0.x.a(this.f3591a, this);
            }
            return true;
        }
    }
}
