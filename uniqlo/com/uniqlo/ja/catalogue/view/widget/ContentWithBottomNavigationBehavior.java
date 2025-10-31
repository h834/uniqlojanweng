package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ic.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentWithBottomNavigationBehavior.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ContentWithBottomNavigationBehavior extends CoordinatorLayout.c<ViewGroup> {

    /* renamed from: a, reason: collision with root package name */
    public float f11113a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentWithBottomNavigationBehavior(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean f(CoordinatorLayout parent, ViewGroup viewGroup, View dependency) {
        ViewGroup child = viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        return dependency instanceof LinearLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout parent, ViewGroup viewGroup, View dependency) {
        ViewGroup child = viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        boolean z10 = false;
        if (!(dependency instanceof LinearLayout)) {
            return false;
        }
        float height = r5.getHeight() - ((LinearLayout) dependency).getTranslationY();
        if (this.f11113a == height) {
            z10 = true;
        }
        if (!z10) {
            child.requestLayout();
            this.f11113a = height;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[EDGE_INSN: B:17:0x004d->B:18:0x004d BREAK  A[LOOP:0: B:2:0x0019->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:0: B:2:0x0019->B:40:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(CoordinatorLayout parent, View view, int i10, int i11, int i12) {
        LinearLayout linearLayout;
        int i13;
        LinearLayout linearLayout2;
        boolean z10;
        int i14;
        boolean z11;
        boolean z12;
        ViewGroup child = (ViewGroup) view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        ArrayList e10 = parent.e(child);
        Intrinsics.checkNotNullExpressionValue(e10, "getDependencies(...)");
        Iterator it = e10.iterator();
        while (true) {
            linearLayout = null;
            i13 = 0;
            if (it.hasNext()) {
                linearLayout2 = it.next();
                View view2 = (View) linearLayout2;
                if (view2 instanceof LinearLayout) {
                    LinearLayout linearLayout3 = (LinearLayout) view2;
                    int childCount = linearLayout3.getChildCount();
                    int i15 = 0;
                    while (true) {
                        if (i15 < childCount) {
                            if (linearLayout3.getChildAt(i15) instanceof b) {
                                z12 = true;
                                break;
                            }
                            i15++;
                        } else {
                            z12 = false;
                            break;
                        }
                    }
                    if (z12) {
                        z11 = true;
                        if (!z11) {
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                }
            } else {
                linearLayout2 = 0;
                break;
            }
        }
        if (linearLayout2 instanceof LinearLayout) {
            linearLayout = linearLayout2;
        }
        if (linearLayout == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size == 0) {
            size = parent.getHeight();
        }
        if (linearLayout.getTranslationY() == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i14 = linearLayout.getHeight();
        } else {
            i14 = 0;
        }
        View childAt = linearLayout.getChildAt(0);
        if (childAt != null) {
            i13 = childAt.getHeight();
        }
        parent.s(child, i10, i11, View.MeasureSpec.makeMeasureSpec((size - i14) + i13, 1073741824));
        return true;
    }
}
