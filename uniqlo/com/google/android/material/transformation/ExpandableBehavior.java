package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

@Deprecated
/* loaded from: classes2.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a, reason: collision with root package name */
    public int f9648a;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f9649a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f9650b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ vc.a f9651c;

        public a(View view, int i10, vc.a aVar) {
            this.f9649a = view;
            this.f9650b = i10;
            this.f9651c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.f9649a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f9648a == this.f9650b) {
                vc.a aVar = this.f9651c;
                expandableBehavior.x((View) aVar, view, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f9648a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean f(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        boolean z10;
        int i10;
        vc.a aVar = (vc.a) view2;
        int i11 = 2;
        if (!aVar.a() ? this.f9648a != 1 : (i10 = this.f9648a) != 0 && i10 != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return false;
        }
        if (aVar.a()) {
            i11 = 1;
        }
        this.f9648a = i11;
        x((View) aVar, view, aVar.a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        vc.a aVar;
        boolean z10;
        int i11;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (!e0.g.c(view)) {
            ArrayList e10 = coordinatorLayout.e(view);
            int size = e10.size();
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    View view2 = (View) e10.get(i12);
                    if (f(coordinatorLayout, view, view2)) {
                        aVar = (vc.a) view2;
                        break;
                    }
                    i12++;
                } else {
                    aVar = null;
                    break;
                }
            }
            if (aVar != null) {
                int i13 = 2;
                if (!aVar.a() ? this.f9648a != 1 : (i11 = this.f9648a) != 0 && i11 != 2) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    if (aVar.a()) {
                        i13 = 1;
                    }
                    this.f9648a = i13;
                    view.getViewTreeObserver().addOnPreDrawListener(new a(view, i13, aVar));
                }
            }
        }
        return false;
    }

    public abstract void x(View view, View view2, boolean z10, boolean z11);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9648a = 0;
    }
}
