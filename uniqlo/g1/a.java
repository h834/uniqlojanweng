package g1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.material.chip.Chip;
import g1.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w.i;
import w0.f;
import w0.g;

/* compiled from: ExploreByTouchHelper.java */
/* loaded from: classes.dex */
public abstract class a extends v0.a {

    /* renamed from: n, reason: collision with root package name */
    public static final Rect f14508n = new Rect(a.e.API_PRIORITY_OTHER, a.e.API_PRIORITY_OTHER, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o, reason: collision with root package name */
    public static final C0191a f14509o = new C0191a();

    /* renamed from: p, reason: collision with root package name */
    public static final b f14510p = new b();
    public final AccessibilityManager h;

    /* renamed from: i, reason: collision with root package name */
    public final View f14515i;

    /* renamed from: j, reason: collision with root package name */
    public c f14516j;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f14511d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final Rect f14512e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final Rect f14513f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    public final int[] f14514g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    public int f14517k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f14518l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public int f14519m = Integer.MIN_VALUE;

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: g1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0191a implements b.a<f> {
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    public class b {
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    public class c extends g {
        public c() {
        }

        @Override // w0.g
        public final f a(int i10) {
            return new f(AccessibilityNodeInfo.obtain(a.this.n(i10).f33709a));
        }

        @Override // w0.g
        public final f b(int i10) {
            int i11;
            a aVar = a.this;
            if (i10 == 2) {
                i11 = aVar.f14517k;
            } else {
                i11 = aVar.f14518l;
            }
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i11);
        }

        @Override // w0.g
        public final boolean c(int i10, int i11, Bundle bundle) {
            int i12;
            a aVar = a.this;
            View view = aVar.f14515i;
            if (i10 != -1) {
                boolean z10 = true;
                if (i11 != 1) {
                    if (i11 != 2) {
                        boolean z11 = false;
                        if (i11 != 64) {
                            if (i11 != 128) {
                                Chip.b bVar = (Chip.b) aVar;
                                if (i11 == 16) {
                                    Chip chip = Chip.this;
                                    if (i10 == 0) {
                                        return chip.performClick();
                                    }
                                    if (i10 == 1) {
                                        chip.playSoundEffect(0);
                                        View.OnClickListener onClickListener = chip.f9163p;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                            z11 = true;
                                        }
                                        if (chip.A) {
                                            chip.f9172z.q(1, 1);
                                        }
                                    }
                                }
                                return z11;
                            }
                            if (aVar.f14517k == i10) {
                                aVar.f14517k = Integer.MIN_VALUE;
                                view.invalidate();
                                aVar.q(i10, 65536);
                            }
                            z10 = false;
                        } else {
                            AccessibilityManager accessibilityManager = aVar.h;
                            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i12 = aVar.f14517k) != i10) {
                                if (i12 != Integer.MIN_VALUE) {
                                    aVar.f14517k = Integer.MIN_VALUE;
                                    aVar.f14515i.invalidate();
                                    aVar.q(i12, 65536);
                                }
                                aVar.f14517k = i10;
                                view.invalidate();
                                aVar.q(i10, 32768);
                            }
                            z10 = false;
                        }
                        return z10;
                    }
                    return aVar.j(i10);
                }
                return aVar.p(i10);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            return e0.d.j(view, i11, bundle);
        }
    }

    public a(@NonNull View view) {
        if (view != null) {
            this.f14515i = view;
            this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.d.c(view) == 0) {
                e0.d.s(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // v0.a
    public final g b(View view) {
        if (this.f14516j == null) {
            this.f14516j = new c();
        }
        return this.f14516j;
    }

    @Override // v0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // v0.a
    public final void d(f fVar, View view) {
        boolean z10;
        View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = Chip.this;
        com.google.android.material.chip.a aVar = chip.f9160e;
        if (aVar != null && aVar.Z) {
            z10 = true;
        } else {
            z10 = false;
        }
        accessibilityNodeInfo.setCheckable(z10);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        fVar.i(chip.getAccessibilityClassName());
        accessibilityNodeInfo.setText(chip.getText());
    }

    public final boolean j(int i10) {
        if (this.f14518l != i10) {
            return false;
        }
        this.f14518l = Integer.MIN_VALUE;
        Chip.b bVar = (Chip.b) this;
        if (i10 == 1) {
            Chip chip = Chip.this;
            chip.u = false;
            chip.refreshDrawableState();
        }
        q(i10, 8);
        return true;
    }

    @NonNull
    public final f k(int i10) {
        boolean z10;
        f g4 = f.g();
        AccessibilityNodeInfo accessibilityNodeInfo = g4.f33709a;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        g4.i("android.view.View");
        Rect rect = f14508n;
        accessibilityNodeInfo.setBoundsInParent(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        g4.f33710b = -1;
        View view = this.f14515i;
        accessibilityNodeInfo.setParent(view);
        o(i10, g4);
        if (g4.f() == null && accessibilityNodeInfo.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f14512e;
        g4.e(rect2);
        if (!rect2.equals(rect)) {
            int actions = accessibilityNodeInfo.getActions();
            if ((actions & 64) == 0) {
                if ((actions & 128) == 0) {
                    accessibilityNodeInfo.setPackageName(view.getContext().getPackageName());
                    g4.f33711c = i10;
                    accessibilityNodeInfo.setSource(view, i10);
                    boolean z11 = false;
                    if (this.f14517k == i10) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        g4.a(128);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        g4.a(64);
                    }
                    if (this.f14518l == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        g4.a(2);
                    } else if (accessibilityNodeInfo.isFocusable()) {
                        g4.a(1);
                    }
                    accessibilityNodeInfo.setFocused(z10);
                    int[] iArr = this.f14514g;
                    view.getLocationOnScreen(iArr);
                    Rect rect3 = this.f14511d;
                    accessibilityNodeInfo.getBoundsInScreen(rect3);
                    if (rect3.equals(rect)) {
                        g4.e(rect3);
                        if (g4.f33710b != -1) {
                            f g10 = f.g();
                            for (int i11 = g4.f33710b; i11 != -1; i11 = g10.f33710b) {
                                g10.f33710b = -1;
                                AccessibilityNodeInfo accessibilityNodeInfo2 = g10.f33709a;
                                accessibilityNodeInfo2.setParent(view, -1);
                                accessibilityNodeInfo2.setBoundsInParent(rect);
                                o(i11, g10);
                                g10.e(rect2);
                                rect3.offset(rect2.left, rect2.top);
                            }
                            g10.h();
                        }
                        rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                    }
                    Rect rect4 = this.f14513f;
                    if (view.getLocalVisibleRect(rect4)) {
                        rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                        if (rect3.intersect(rect4)) {
                            accessibilityNodeInfo.setBoundsInScreen(rect3);
                            if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                                Object parent = view.getParent();
                                while (true) {
                                    if (parent instanceof View) {
                                        View view2 = (View) parent;
                                        if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                            break;
                                        }
                                        parent = view2.getParent();
                                    } else if (parent != null) {
                                        z11 = true;
                                    }
                                }
                            }
                            if (z11) {
                                accessibilityNodeInfo.setVisibleToUser(true);
                            }
                        }
                    }
                    return g4;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0145, code lost:
    
        if (r14 < ((r15 * r15) + ((r13 * 13) * r13))) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(int i10, Rect rect) {
        f fVar;
        int i11;
        boolean z10;
        int i12;
        Object obj;
        f fVar2;
        int lastIndexOf;
        Object obj2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        i iVar = new i();
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            iVar.e(((Integer) arrayList.get(i18)).intValue(), k(((Integer) arrayList.get(i18)).intValue()));
        }
        int i19 = this.f14518l;
        int i20 = Integer.MIN_VALUE;
        if (i19 == Integer.MIN_VALUE) {
            fVar = null;
        } else {
            fVar = (f) iVar.d(i19, null);
        }
        C0191a c0191a = f14509o;
        b bVar = f14510p;
        View view = this.f14515i;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i21 = this.f14518l;
            if (i21 != Integer.MIN_VALUE) {
                n(i21).e(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130) {
                                rect2.set(0, -1, width, -1);
                                i14 = 0;
                            } else {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                        } else {
                            rect2.set(-1, 0, -1, height);
                            i14 = 0;
                        }
                    } else {
                        i14 = 0;
                        rect2.set(0, height, width, height);
                    }
                } else {
                    i14 = 0;
                    rect2.set(width, 0, width, height);
                }
                Rect rect3 = new Rect(rect2);
                if (i10 == 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130) {
                                rect3.offset(i14, -(rect2.height() + 1));
                            } else {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                        } else {
                            rect3.offset(-(rect2.width() + 1), i14);
                        }
                    } else {
                        rect3.offset(i14, rect2.height() + 1);
                    }
                } else {
                    rect3.offset(rect2.width() + 1, i14);
                }
                bVar.getClass();
                i15 = iVar.f33704c;
                Rect rect4 = new Rect();
                f fVar3 = null;
                for (i16 = i14; i16 < i15; i16++) {
                    f fVar4 = (f) iVar.f33703b[i16];
                    if (fVar4 != fVar) {
                        c0191a.getClass();
                        fVar4.e(rect4);
                        if (g1.b.c(i10, rect2, rect4)) {
                            if (g1.b.c(i10, rect2, rect3) && !g1.b.a(i10, rect2, rect4, rect3)) {
                                if (!g1.b.a(i10, rect2, rect3, rect4)) {
                                    int d5 = g1.b.d(i10, rect2, rect4);
                                    int e10 = g1.b.e(i10, rect2, rect4);
                                    int i22 = (e10 * e10) + (d5 * 13 * d5);
                                    int d10 = g1.b.d(i10, rect2, rect3);
                                    int e11 = g1.b.e(i10, rect2, rect3);
                                }
                            }
                            i17 = 1;
                            if (i17 == 0) {
                                rect3.set(rect4);
                                fVar3 = fVar4;
                            }
                        }
                        i17 = i14;
                        if (i17 == 0) {
                        }
                    }
                }
                i11 = i14;
                fVar2 = fVar3;
                i12 = -1;
            }
            i14 = 0;
            Rect rect32 = new Rect(rect2);
            if (i10 == 17) {
            }
            bVar.getClass();
            i15 = iVar.f33704c;
            Rect rect42 = new Rect();
            f fVar32 = null;
            while (i16 < i15) {
            }
            i11 = i14;
            fVar2 = fVar32;
            i12 = -1;
        } else {
            i11 = 0;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.e.d(view) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            bVar.getClass();
            int i23 = iVar.f33704c;
            ArrayList arrayList2 = new ArrayList(i23);
            for (int i24 = 0; i24 < i23; i24++) {
                arrayList2.add((f) iVar.f33703b[i24]);
            }
            Collections.sort(arrayList2, new b.C0192b(z10, c0191a));
            if (i10 != 1) {
                if (i10 == 2) {
                    int size = arrayList2.size();
                    if (fVar == null) {
                        lastIndexOf = -1;
                    } else {
                        lastIndexOf = arrayList2.lastIndexOf(fVar);
                    }
                    int i25 = lastIndexOf + 1;
                    if (i25 < size) {
                        obj2 = arrayList2.get(i25);
                    } else {
                        obj2 = null;
                    }
                    i12 = -1;
                    obj = obj2;
                } else {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
            } else {
                int size2 = arrayList2.size();
                if (fVar != null) {
                    size2 = arrayList2.indexOf(fVar);
                }
                i12 = -1;
                int i26 = size2 - 1;
                if (i26 >= 0) {
                    obj = arrayList2.get(i26);
                } else {
                    obj = null;
                }
            }
            fVar2 = (f) obj;
        }
        if (fVar2 != null) {
            int i27 = i11;
            while (true) {
                if (i27 < iVar.f33704c) {
                    if (iVar.f33703b[i27] == fVar2) {
                        i13 = i27;
                        break;
                    }
                    i27++;
                } else {
                    i13 = i12;
                    break;
                }
            }
            i20 = iVar.f33702a[i13];
        }
        return p(i20);
    }

    @NonNull
    public final f n(int i10) {
        if (i10 == -1) {
            View view = this.f14515i;
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            f fVar = new f(obtain);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            view.onInitializeAccessibilityNodeInfo(obtain);
            ArrayList arrayList = new ArrayList();
            l(arrayList);
            if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
                throw new RuntimeException("Views cannot have both real and virtual children");
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                fVar.f33709a.addChild(view, ((Integer) arrayList.get(i11)).intValue());
            }
            return fVar;
        }
        return k(i10);
    }

    public abstract void o(int i10, @NonNull f fVar);

    public final boolean p(int i10) {
        int i11;
        View view = this.f14515i;
        if ((!view.isFocused() && !view.requestFocus()) || (i11 = this.f14518l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            j(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f14518l = i10;
        Chip.b bVar = (Chip.b) this;
        if (i10 == 1) {
            Chip chip = Chip.this;
            chip.u = true;
            chip.refreshDrawableState();
        }
        q(i10, 8);
        return true;
    }

    public final void q(int i10, int i11) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i10 == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.f14515i).getParent()) == null) {
            return;
        }
        if (i10 != -1) {
            obtain = AccessibilityEvent.obtain(i11);
            f n10 = n(i10);
            obtain.getText().add(n10.f());
            AccessibilityNodeInfo accessibilityNodeInfo = n10.f33709a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            w0.i.a(obtain, view, i10);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
