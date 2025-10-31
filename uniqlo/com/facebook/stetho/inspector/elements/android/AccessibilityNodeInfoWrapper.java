package com.facebook.stetho.inspector.elements.android;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import com.facebook.stetho.common.android.AccessibilityUtil;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;

/* loaded from: classes.dex */
public final class AccessibilityNodeInfoWrapper {
    public static f createNodeInfoFromView(View view) {
        f g4 = f.g();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        view.onInitializeAccessibilityNodeInfo(g4.f33709a);
        return g4;
    }

    public static String getActions(View view) {
        String str;
        f createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            StringBuilder sb2 = new StringBuilder();
            for (f.a aVar : createNodeInfoFromView.d()) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                int a10 = aVar.a();
                if (a10 != 1) {
                    if (a10 != 2) {
                        switch (a10) {
                            case 4:
                                sb2.append("select");
                                break;
                            case 8:
                                sb2.append("clear-selection");
                                break;
                            case 16:
                                sb2.append("click");
                                break;
                            case 32:
                                sb2.append("long-click");
                                break;
                            case 64:
                                sb2.append("accessibility-focus");
                                break;
                            case 128:
                                sb2.append("clear-accessibility-focus");
                                break;
                            case 256:
                                sb2.append("next-at-movement-granularity");
                                break;
                            case 512:
                                sb2.append("previous-at-movement-granularity");
                                break;
                            case 1024:
                                sb2.append("next-html-element");
                                break;
                            case 2048:
                                sb2.append("previous-html-element");
                                break;
                            case 4096:
                                sb2.append("scroll-forward");
                                break;
                            case 8192:
                                sb2.append("scroll-backward");
                                break;
                            case 16384:
                                sb2.append("copy");
                                break;
                            case 32768:
                                sb2.append("paste");
                                break;
                            case 65536:
                                sb2.append("cut");
                                break;
                            case 131072:
                                sb2.append("set-selection");
                                break;
                            default:
                                CharSequence b9 = aVar.b();
                                if (b9 != null) {
                                    sb2.append(b9);
                                    break;
                                } else {
                                    sb2.append("unknown");
                                    break;
                                }
                        }
                    } else {
                        sb2.append("clear-focus");
                    }
                } else {
                    sb2.append("focus");
                }
            }
            if (sb2.length() > 0) {
                str = sb2.toString();
            } else {
                str = null;
            }
            return str;
        } finally {
            createNodeInfoFromView.h();
        }
    }

    public static CharSequence getDescription(View view) {
        boolean z10;
        CharSequence charSequence;
        f createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            CharSequence contentDescription = createNodeInfoFromView.f33709a.getContentDescription();
            CharSequence f10 = createNodeInfoFromView.f();
            if (!TextUtils.isEmpty(f10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = view instanceof EditText;
            if (!TextUtils.isEmpty(contentDescription) && (!z11 || !z10)) {
                return contentDescription;
            }
            if (z10) {
                return f10;
            }
            String str = null;
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                f g4 = f.g();
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                childAt.onInitializeAccessibilityNodeInfo(g4.f33709a);
                if (AccessibilityUtil.isSpeakingNode(g4, childAt) && !AccessibilityUtil.isAccessibilityFocusable(g4, childAt)) {
                    charSequence = getDescription(childAt);
                } else {
                    charSequence = null;
                }
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(charSequence);
                }
                g4.h();
            }
            if (sb2.length() > 0) {
                str = sb2.toString();
            }
            return str;
        } finally {
            createNodeInfoFromView.h();
        }
    }

    public static String getFocusableReasons(View view) {
        f createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            boolean hasText = AccessibilityUtil.hasText(createNodeInfoFromView);
            boolean isCheckable = createNodeInfoFromView.f33709a.isCheckable();
            boolean hasNonActionableSpeakingDescendants = AccessibilityUtil.hasNonActionableSpeakingDescendants(createNodeInfoFromView, view);
            if (AccessibilityUtil.isActionableForAccessibility(createNodeInfoFromView)) {
                if (createNodeInfoFromView.f33709a.getChildCount() <= 0) {
                    return "View is actionable and has no children.";
                }
                if (hasText) {
                    return "View is actionable and has a description.";
                }
                if (isCheckable) {
                    return "View is actionable and checkable.";
                }
                if (hasNonActionableSpeakingDescendants) {
                    return "View is actionable and has non-actionable descendants with descriptions.";
                }
            }
            if (AccessibilityUtil.isTopLevelScrollItem(createNodeInfoFromView, view)) {
                if (hasText) {
                    return "View is a direct child of a scrollable container and has a description.";
                }
                if (isCheckable) {
                    return "View is a direct child of a scrollable container and is checkable.";
                }
                if (hasNonActionableSpeakingDescendants) {
                    return "View is a direct child of a scrollable container and has non-actionable descendants with descriptions.";
                }
            }
            if (hasText) {
                return "View has a description and is not actionable, but has no actionable ancestor.";
            }
            createNodeInfoFromView.h();
            return null;
        } finally {
            createNodeInfoFromView.h();
        }
    }

    public static boolean getIgnored(View view) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int c10 = e0.d.c(view);
        if (c10 == 2 || c10 == 4) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (e0.d.c((View) parent) == 4) {
                return true;
            }
        }
        f createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            if (!createNodeInfoFromView.f33709a.isVisibleToUser()) {
                return true;
            }
            if (AccessibilityUtil.isAccessibilityFocusable(createNodeInfoFromView, view)) {
                if (createNodeInfoFromView.f33709a.getChildCount() <= 0) {
                    return false;
                }
                if (!AccessibilityUtil.isSpeakingNode(createNodeInfoFromView, view)) {
                    return true;
                }
                return false;
            }
            if (AccessibilityUtil.hasFocusableAncestor(createNodeInfoFromView, view) || !AccessibilityUtil.hasText(createNodeInfoFromView)) {
                return true;
            }
            return false;
        } finally {
            createNodeInfoFromView.h();
        }
    }

    public static String getIgnoredReasons(View view) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int c10 = e0.d.c(view);
        if (c10 == 2) {
            return "View has importantForAccessibility set to 'NO'.";
        }
        if (c10 == 4) {
            return "View has importantForAccessibility set to 'NO_HIDE_DESCENDANTS'.";
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (e0.d.c((View) parent) == 4) {
                return "An ancestor View has importantForAccessibility set to 'NO_HIDE_DESCENDANTS'.";
            }
        }
        f createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            if (!createNodeInfoFromView.f33709a.isVisibleToUser()) {
                return "View is not visible.";
            }
            if (AccessibilityUtil.isAccessibilityFocusable(createNodeInfoFromView, view)) {
                return "View is actionable, but has no description.";
            }
            if (AccessibilityUtil.hasText(createNodeInfoFromView)) {
                return "View is not actionable, and an ancestor View has co-opted its description.";
            }
            return "View is not actionable and has no description.";
        } finally {
            createNodeInfoFromView.h();
        }
    }

    public static boolean getIsAccessibilityFocused(View view) {
        f createNodeInfoFromView = createNodeInfoFromView(view);
        boolean isAccessibilityFocused = createNodeInfoFromView.f33709a.isAccessibilityFocused();
        createNodeInfoFromView.h();
        return isAccessibilityFocused;
    }
}
