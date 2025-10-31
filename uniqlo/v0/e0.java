package v0;

import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import v0.a;
import v0.c;
import v0.v0;
import w0.f;

/* compiled from: ViewCompat.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, p0> f32846a;

    /* renamed from: b, reason: collision with root package name */
    public static Field f32847b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f32848c;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f32849d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f32850e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f32851f;

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static abstract class b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final int f32853a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<T> f32854b;

        /* renamed from: c, reason: collision with root package name */
        public final int f32855c;

        /* renamed from: d, reason: collision with root package name */
        public final int f32856d;

        public b(int i10, Class<T> cls, int i11, int i12) {
            this.f32853a = i10;
            this.f32854b = cls;
            this.f32856d = i11;
            this.f32855c = i12;
        }

        public static boolean a(Boolean bool, Boolean bool2) {
            boolean z10;
            boolean z11;
            if (bool != null && bool.booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (bool2 != null && bool2.booleanValue()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11) {
                return true;
            }
            return false;
        }

        public abstract T b(View view);

        public abstract void c(View view, T t7);

        public final T d(View view) {
            boolean z10;
            if (Build.VERSION.SDK_INT >= this.f32855c) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return b(view);
            }
            T t7 = (T) view.getTag(this.f32853a);
            if (this.f32854b.isInstance(t7)) {
                return t7;
            }
            return null;
        }

        public final void e(View view, T t7) {
            boolean z10;
            v0.a aVar;
            if (Build.VERSION.SDK_INT >= this.f32855c) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                c(view, t7);
                return;
            }
            if (f(d(view), t7)) {
                View.AccessibilityDelegate c10 = e0.c(view);
                if (c10 == null) {
                    aVar = null;
                } else if (c10 instanceof a.C0462a) {
                    aVar = ((a.C0462a) c10).f32830a;
                } else {
                    aVar = new v0.a(c10);
                }
                if (aVar == null) {
                    aVar = new v0.a();
                }
                e0.m(view, aVar);
                view.setTag(this.f32853a, t7);
                e0.g(view, this.f32856d);
            }
        }

        public abstract boolean f(T t7, T t10);
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class c {
        public static boolean a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class d {
        public static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        public static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        public static int c(View view) {
            return view.getImportantForAccessibility();
        }

        public static int d(View view) {
            return view.getMinimumHeight();
        }

        public static int e(View view) {
            return view.getMinimumWidth();
        }

        public static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        public static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        public static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        public static boolean i(View view) {
            return view.hasTransientState();
        }

        public static boolean j(View view, int i10, Bundle bundle) {
            return view.performAccessibilityAction(i10, bundle);
        }

        public static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        public static void l(View view, int i10, int i11, int i12, int i13) {
            view.postInvalidateOnAnimation(i10, i11, i12, i13);
        }

        public static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        public static void n(View view, Runnable runnable, long j10) {
            view.postOnAnimationDelayed(runnable, j10);
        }

        public static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        public static void p(View view) {
            view.requestFitSystemWindows();
        }

        public static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        public static void r(View view, boolean z10) {
            view.setHasTransientState(z10);
        }

        public static void s(View view, int i10) {
            view.setImportantForAccessibility(i10);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class e {
        public static int a() {
            return View.generateViewId();
        }

        public static Display b(@NonNull View view) {
            return view.getDisplay();
        }

        public static int c(View view) {
            return view.getLabelFor();
        }

        public static int d(View view) {
            return view.getLayoutDirection();
        }

        public static int e(View view) {
            return view.getPaddingEnd();
        }

        public static int f(View view) {
            return view.getPaddingStart();
        }

        public static boolean g(View view) {
            return view.isPaddingRelative();
        }

        public static void h(View view, int i10) {
            view.setLabelFor(i10);
        }

        public static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        public static void j(View view, int i10) {
            view.setLayoutDirection(i10);
        }

        public static void k(View view, int i10, int i11, int i12, int i13) {
            view.setPaddingRelative(i10, i11, i12, i13);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class f {
        public static Rect a(@NonNull View view) {
            return view.getClipBounds();
        }

        public static boolean b(@NonNull View view) {
            return view.isInLayout();
        }

        public static void c(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class g {
        public static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        public static boolean b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        public static boolean c(@NonNull View view) {
            return view.isLaidOut();
        }

        public static boolean d(@NonNull View view) {
            return view.isLayoutDirectionResolved();
        }

        public static void e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i10);
        }

        public static void f(View view, int i10) {
            view.setAccessibilityLiveRegion(i10);
        }

        public static void g(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setContentChangeTypes(i10);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class h {
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class i {

        /* compiled from: ViewCompat.java */
        /* loaded from: classes.dex */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            public v0 f32857a = null;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f32858b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ u f32859c;

            public a(View view, u uVar) {
                this.f32858b = view;
                this.f32859c = uVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                v0 i10 = v0.i(view, windowInsets);
                int i11 = Build.VERSION.SDK_INT;
                u uVar = this.f32859c;
                if (i11 < 30) {
                    i.a(windowInsets, this.f32858b);
                    if (i10.equals(this.f32857a)) {
                        return uVar.b(view, i10).h();
                    }
                }
                this.f32857a = i10;
                v0 b9 = uVar.b(view, i10);
                if (i11 >= 30) {
                    return b9.h();
                }
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                h.c(view);
                return b9.h();
            }
        }

        public static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static v0 b(@NonNull View view, @NonNull v0 v0Var, @NonNull Rect rect) {
            WindowInsets h = v0Var.h();
            if (h != null) {
                return v0.i(view, view.computeSystemWindowInsets(h, rect));
            }
            rect.setEmpty();
            return v0Var;
        }

        public static boolean c(@NonNull View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        public static boolean d(@NonNull View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        public static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        public static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        public static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        public static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        public static float i(View view) {
            return view.getElevation();
        }

        public static v0 j(@NonNull View view) {
            v0.e bVar;
            if (v0.a.f32917d && view.isAttachedToWindow()) {
                try {
                    Object obj = v0.a.f32914a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) v0.a.f32915b.get(obj);
                        Rect rect2 = (Rect) v0.a.f32916c.get(obj);
                        if (rect != null && rect2 != null) {
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 30) {
                                bVar = new v0.d();
                            } else if (i10 >= 29) {
                                bVar = new v0.c();
                            } else {
                                bVar = new v0.b();
                            }
                            bVar.e(m0.b.b(rect.left, rect.top, rect.right, rect.bottom));
                            bVar.g(m0.b.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                            v0 b9 = bVar.b();
                            b9.f32913a.p(b9);
                            b9.f32913a.d(view.getRootView());
                            return b9;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        public static String k(View view) {
            return view.getTransitionName();
        }

        public static float l(View view) {
            return view.getTranslationZ();
        }

        public static float m(@NonNull View view) {
            return view.getZ();
        }

        public static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        public static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        public static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        public static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void s(View view, float f10) {
            view.setElevation(f10);
        }

        public static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        public static void u(@NonNull View view, u uVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, uVar);
            }
            if (uVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, uVar));
            }
        }

        public static void v(View view, String str) {
            view.setTransitionName(str);
        }

        public static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        public static void x(@NonNull View view, float f10) {
            view.setZ(f10);
        }

        public static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        public static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class j {
        public static v0 a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            v0 i10 = v0.i(null, rootWindowInsets);
            v0.k kVar = i10.f32913a;
            kVar.p(i10);
            kVar.d(view.getRootView());
            return i10;
        }

        public static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        public static void c(@NonNull View view, int i10) {
            view.setScrollIndicators(i10);
        }

        public static void d(@NonNull View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class k {
        public static void a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        public static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        public static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        public static void d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        public static boolean e(@NonNull View view, ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        public static void f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class l {
        public static void a(@NonNull View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        public static int b(View view) {
            return view.getImportantForAutofill();
        }

        public static int c(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        public static boolean d(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        public static boolean e(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        public static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        public static boolean g(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        public static View h(@NonNull View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        public static boolean i(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        public static void j(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        public static void k(@NonNull View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        public static void l(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        public static void m(@NonNull View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        public static void n(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        public static void o(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class m {
        public static void a(@NonNull View view, @NonNull final r rVar) {
            w.h hVar = (w.h) view.getTag(R.id.tag_unhandled_key_listeners);
            if (hVar == null) {
                hVar = new w.h();
                view.setTag(R.id.tag_unhandled_key_listeners, hVar);
            }
            Objects.requireNonNull(rVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener(rVar) { // from class: v0.f0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    throw null;
                }
            };
            hVar.put(rVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        public static void e(@NonNull View view, @NonNull r rVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            w.h hVar = (w.h) view.getTag(R.id.tag_unhandled_key_listeners);
            if (hVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) hVar.getOrDefault(rVar, null)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            }
        }

        public static <T> T f(View view, int i10) {
            return (T) view.requireViewById(i10);
        }

        public static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        public static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class n {
        public static View.AccessibilityDelegate a(View view) {
            View.AccessibilityDelegate accessibilityDelegate;
            accessibilityDelegate = view.getAccessibilityDelegate();
            return accessibilityDelegate;
        }

        public static List<Rect> b(View view) {
            List<Rect> systemGestureExclusionRects;
            systemGestureExclusionRects = view.getSystemGestureExclusionRects();
            return systemGestureExclusionRects;
        }

        public static void c(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        public static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class o {
        public static CharSequence a(View view) {
            CharSequence stateDescription;
            stateDescription = view.getStateDescription();
            return stateDescription;
        }

        public static x0 b(@NonNull View view) {
            WindowInsetsController windowInsetsController;
            windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return new x0(windowInsetsController);
            }
            return null;
        }

        public static void c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static final class p {
        public static String[] a(@NonNull View view) {
            String[] receiveContentMimeTypes;
            receiveContentMimeTypes = view.getReceiveContentMimeTypes();
            return receiveContentMimeTypes;
        }

        public static v0.c b(@NonNull View view, @NonNull v0.c cVar) {
            ContentInfo performReceiveContent;
            ContentInfo d5 = cVar.f32832a.d();
            Objects.requireNonNull(d5);
            performReceiveContent = view.performReceiveContent(d5);
            if (performReceiveContent == null) {
                return null;
            }
            if (performReceiveContent == d5) {
                return cVar;
            }
            return new v0.c(new c.d(performReceiveContent));
        }

        public static void c(@NonNull View view, String[] strArr, v vVar) {
            if (vVar != null) {
                view.setOnReceiveContentListener(strArr, new q(vVar));
            } else {
                view.setOnReceiveContentListener(strArr, null);
            }
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static final class q implements OnReceiveContentListener {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final v f32860a;

        public q(@NonNull v vVar) {
            this.f32860a = vVar;
        }

        @Override // android.view.OnReceiveContentListener
        public final ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            v0.c cVar = new v0.c(new c.d(contentInfo));
            v0.c a10 = this.f32860a.a(view, cVar);
            if (a10 == null) {
                return null;
            }
            if (a10 == cVar) {
                return contentInfo;
            }
            ContentInfo d5 = a10.f32832a.d();
            Objects.requireNonNull(d5);
            return d5;
        }
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public interface r {
        boolean a();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [v0.z] */
    static {
        new AtomicInteger(1);
        f32846a = null;
        f32848c = false;
        f32849d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f32850e = new w() { // from class: v0.z
            @Override // v0.w
            public final c a(c cVar) {
                return cVar;
            }
        };
        f32851f = new a();
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        if (f32846a == null) {
            f32846a = new WeakHashMap<>();
        }
        p0 p0Var = f32846a.get(view);
        if (p0Var == null) {
            p0 p0Var2 = new p0(view);
            f32846a.put(view, p0Var2);
            return p0Var2;
        }
        return p0Var;
    }

    @NonNull
    public static v0 b(@NonNull View view, @NonNull v0 v0Var) {
        WindowInsets h10 = v0Var.h();
        if (h10 != null) {
            WindowInsets a10 = h.a(view, h10);
            if (!a10.equals(h10)) {
                return v0.i(view, a10);
            }
        }
        return v0Var;
    }

    public static View.AccessibilityDelegate c(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return n.a(view);
        }
        if (f32848c) {
            return null;
        }
        if (f32847b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f32847b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f32848c = true;
                return null;
            }
        }
        try {
            Object obj = f32847b.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            f32848c = true;
            return null;
        }
    }

    public static CharSequence d(@NonNull View view) {
        return m.b(view);
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static String[] f(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return p.a(view);
        }
        return (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void g(View view, int i10) {
        boolean z10;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (!accessibilityManager.isEnabled()) {
            return;
        }
        if (d(view) != null && view.isShown() && view.getWindowVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i11 = 32;
        if (g.a(view) == 0 && !z10) {
            if (i10 == 32) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain);
                obtain.setEventType(32);
                g.g(obtain, i10);
                obtain.setSource(view);
                view.onPopulateAccessibilityEvent(obtain);
                obtain.getText().add(d(view));
                accessibilityManager.sendAccessibilityEvent(obtain);
                return;
            }
            if (view.getParent() != null) {
                try {
                    g.e(view.getParent(), view, view, i10);
                    return;
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                    return;
                }
            }
            return;
        }
        AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
        if (!z10) {
            i11 = 2048;
        }
        obtain2.setEventType(i11);
        g.g(obtain2, i10);
        if (z10) {
            obtain2.getText().add(d(view));
            if (d.c(view) == 0) {
                d.s(view, 1);
            }
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (d.c((View) parent) == 4) {
                    d.s(view, 2);
                    break;
                }
                parent = parent.getParent();
            }
        }
        view.sendAccessibilityEventUnchecked(obtain2);
    }

    @NonNull
    public static v0 h(@NonNull View view, @NonNull v0 v0Var) {
        WindowInsets h10 = v0Var.h();
        if (h10 != null) {
            WindowInsets b9 = h.b(view, h10);
            if (!b9.equals(h10)) {
                return v0.i(view, b9);
            }
        }
        return v0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v0.c i(@NonNull View view, @NonNull v0.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return p.b(view, cVar);
        }
        v vVar = (v) view.getTag(R.id.tag_on_receive_content_listener);
        w wVar = f32850e;
        if (vVar != null) {
            v0.c a10 = vVar.a(view, cVar);
            if (a10 == null) {
                return null;
            }
            if (view instanceof w) {
                wVar = (w) view;
            }
            return wVar.a(a10);
        }
        if (view instanceof w) {
            wVar = (w) view;
        }
        return wVar.a(cVar);
    }

    public static void j(View view, int i10) {
        ArrayList e10 = e(view);
        for (int i11 = 0; i11 < e10.size(); i11++) {
            if (((f.a) e10.get(i11)).a() == i10) {
                e10.remove(i11);
                return;
            }
        }
    }

    public static void k(@NonNull View view, @NonNull f.a aVar, w0.j jVar) {
        v0.a aVar2;
        if (jVar == null) {
            j(view, aVar.a());
            g(view, 0);
            return;
        }
        f.a aVar3 = new f.a(null, aVar.f33720b, null, jVar, aVar.f33721c);
        View.AccessibilityDelegate c10 = c(view);
        if (c10 == null) {
            aVar2 = null;
        } else if (c10 instanceof a.C0462a) {
            aVar2 = ((a.C0462a) c10).f32830a;
        } else {
            aVar2 = new v0.a(c10);
        }
        if (aVar2 == null) {
            aVar2 = new v0.a();
        }
        m(view, aVar2);
        j(view, aVar3.a());
        e(view).add(aVar3);
        g(view, 0);
    }

    public static void l(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.c(view, context, iArr, attributeSet, typedArray, i10, 0);
        }
    }

    public static void m(@NonNull View view, v0.a aVar) {
        a.C0462a c0462a;
        if (aVar == null && (c(view) instanceof a.C0462a)) {
            aVar = new v0.a();
        }
        if (aVar == null) {
            c0462a = null;
        } else {
            c0462a = aVar.f32829b;
        }
        view.setAccessibilityDelegate(c0462a);
    }

    public static void n(@NonNull View view, CharSequence charSequence) {
        boolean z10;
        new b0().e(view, charSequence);
        a aVar = f32851f;
        if (charSequence != null) {
            WeakHashMap<View, Boolean> weakHashMap = aVar.f32852a;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z10));
            view.addOnAttachStateChangeListener(aVar);
            if (g.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
                return;
            }
            return;
        }
        aVar.f32852a.remove(view);
        view.removeOnAttachStateChangeListener(aVar);
        d.o(view.getViewTreeObserver(), aVar);
    }

    /* compiled from: ViewCompat.java */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final WeakHashMap<View, Boolean> f32852a = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
