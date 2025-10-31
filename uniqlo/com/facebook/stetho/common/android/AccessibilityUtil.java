package com.facebook.stetho.common.android;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.Spinner;
import java.util.List;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;

/* loaded from: classes.dex */
public final class AccessibilityUtil {
    private AccessibilityUtil() {
    }

    public static boolean hasFocusableAncestor(f fVar, View view) {
        if (fVar == null || view == null) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        Object f10 = e0.d.f(view);
        if (!(f10 instanceof View)) {
            return false;
        }
        f g4 = f.g();
        try {
            ((View) f10).onInitializeAccessibilityNodeInfo(g4.f33709a);
            if (isAccessibilityFocusable(g4, (View) f10)) {
                return true;
            }
            if (!hasFocusableAncestor(g4, (View) f10)) {
                return false;
            }
            return true;
        } finally {
            g4.h();
        }
    }

    public static boolean hasNonActionableSpeakingDescendants(f fVar, View view) {
        if (fVar != null && view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    f g4 = f.g();
                    try {
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        childAt.onInitializeAccessibilityNodeInfo(g4.f33709a);
                        if (!isAccessibilityFocusable(g4, childAt) && isSpeakingNode(g4, childAt)) {
                            g4.h();
                            return true;
                        }
                    } finally {
                        g4.h();
                    }
                }
            }
        }
        return false;
    }

    public static boolean hasText(f fVar) {
        if (fVar == null) {
            return false;
        }
        if (TextUtils.isEmpty(fVar.f()) && TextUtils.isEmpty(fVar.f33709a.getContentDescription())) {
            return false;
        }
        return true;
    }

    public static boolean isAccessibilityFocusable(f fVar, View view) {
        if (fVar == null || view == null || !fVar.f33709a.isVisibleToUser()) {
            return false;
        }
        if (isActionableForAccessibility(fVar)) {
            return true;
        }
        if (!isTopLevelScrollItem(fVar, view) || !isSpeakingNode(fVar, view)) {
            return false;
        }
        return true;
    }

    public static boolean isActionableForAccessibility(f fVar) {
        if (fVar == null) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        if (accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable() || accessibilityNodeInfo.isFocusable()) {
            return true;
        }
        List<f.a> d5 = fVar.d();
        if (!d5.contains(16) && !d5.contains(32) && !d5.contains(1)) {
            return false;
        }
        return true;
    }

    public static boolean isSpeakingNode(f fVar, View view) {
        if (fVar == null || view == null) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        if (!accessibilityNodeInfo.isVisibleToUser()) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int c10 = e0.d.c(view);
        if (c10 == 4) {
            return false;
        }
        if (c10 == 2 && accessibilityNodeInfo.getChildCount() <= 0) {
            return false;
        }
        if (!accessibilityNodeInfo.isCheckable() && !hasText(fVar) && !hasNonActionableSpeakingDescendants(fVar, view)) {
            return false;
        }
        return true;
    }

    public static boolean isTopLevelScrollItem(f fVar, View view) {
        if (fVar == null || view == null) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        View view2 = (View) e0.d.f(view);
        if (view2 == null) {
            return false;
        }
        if (fVar.f33709a.isScrollable()) {
            return true;
        }
        List<f.a> d5 = fVar.d();
        if (d5.contains(4096) || d5.contains(8192)) {
            return true;
        }
        if (view2 instanceof Spinner) {
            return false;
        }
        if (!(view2 instanceof AdapterView) && !(view2 instanceof ScrollView) && !(view2 instanceof HorizontalScrollView)) {
            return false;
        }
        return true;
    }
}
