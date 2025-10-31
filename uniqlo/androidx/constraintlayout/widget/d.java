package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import java.util.HashMap;
import mp.t;

/* compiled from: Constraints.java */
/* loaded from: classes.dex */
public final class d extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public c f2958a;

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public c getConstraintSet() {
        if (this.f2958a == null) {
            this.f2958a = new c();
        }
        c cVar = this.f2958a;
        cVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, c.a> hashMap = cVar.f2876c;
        hashMap.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            a aVar = (a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f2875b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                hashMap.put(Integer.valueOf(id2), new c.a());
            }
            c.a aVar2 = hashMap.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof b) {
                    b bVar = (b) childAt;
                    aVar2.c(id2, aVar);
                    if (bVar instanceof Barrier) {
                        c.b bVar2 = aVar2.f2880d;
                        bVar2.f2907h0 = 1;
                        Barrier barrier = (Barrier) bVar;
                        bVar2.f2905f0 = barrier.getType();
                        bVar2.f2909i0 = barrier.getReferencedIds();
                        bVar2.g0 = barrier.getMargin();
                    }
                }
                aVar2.c(id2, aVar);
            }
        }
        return this.f2958a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    /* compiled from: Constraints.java */
    /* loaded from: classes.dex */
    public static class a extends ConstraintLayout.b {
        public final float A0;
        public final float B0;
        public final float C0;
        public final float D0;

        /* renamed from: r0, reason: collision with root package name */
        public final float f2959r0;

        /* renamed from: s0, reason: collision with root package name */
        public final boolean f2960s0;

        /* renamed from: t0, reason: collision with root package name */
        public final float f2961t0;

        /* renamed from: u0, reason: collision with root package name */
        public final float f2962u0;

        /* renamed from: v0, reason: collision with root package name */
        public final float f2963v0;

        /* renamed from: w0, reason: collision with root package name */
        public final float f2964w0;

        /* renamed from: x0, reason: collision with root package name */
        public final float f2965x0;

        /* renamed from: y0, reason: collision with root package name */
        public final float f2966y0;

        /* renamed from: z0, reason: collision with root package name */
        public final float f2967z0;

        public a() {
            super(-2, -2);
            this.f2959r0 = 1.0f;
            this.f2960s0 = false;
            this.f2961t0 = 0.0f;
            this.f2962u0 = 0.0f;
            this.f2963v0 = 0.0f;
            this.f2964w0 = 0.0f;
            this.f2965x0 = 1.0f;
            this.f2966y0 = 1.0f;
            this.f2967z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2959r0 = 1.0f;
            this.f2960s0 = false;
            this.f2961t0 = 0.0f;
            this.f2962u0 = 0.0f;
            this.f2963v0 = 0.0f;
            this.f2964w0 = 0.0f;
            this.f2965x0 = 1.0f;
            this.f2966y0 = 1.0f;
            this.f2967z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23559e);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    this.f2959r0 = obtainStyledAttributes.getFloat(index, this.f2959r0);
                } else if (index == 28) {
                    this.f2961t0 = obtainStyledAttributes.getFloat(index, this.f2961t0);
                    this.f2960s0 = true;
                } else if (index == 23) {
                    this.f2963v0 = obtainStyledAttributes.getFloat(index, this.f2963v0);
                } else if (index == 24) {
                    this.f2964w0 = obtainStyledAttributes.getFloat(index, this.f2964w0);
                } else if (index == 22) {
                    this.f2962u0 = obtainStyledAttributes.getFloat(index, this.f2962u0);
                } else if (index == 20) {
                    this.f2965x0 = obtainStyledAttributes.getFloat(index, this.f2965x0);
                } else if (index == 21) {
                    this.f2966y0 = obtainStyledAttributes.getFloat(index, this.f2966y0);
                } else if (index == 16) {
                    this.f2967z0 = obtainStyledAttributes.getFloat(index, this.f2967z0);
                } else if (index == 17) {
                    this.A0 = obtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == 18) {
                    this.B0 = obtainStyledAttributes.getFloat(index, this.B0);
                } else if (index == 19) {
                    this.C0 = obtainStyledAttributes.getFloat(index, this.C0);
                } else if (index == 27) {
                    this.D0 = obtainStyledAttributes.getFloat(index, this.D0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
