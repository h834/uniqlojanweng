package v0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* compiled from: NestedScrollingChildHelper.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f32878a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f32879b;

    /* renamed from: c, reason: collision with root package name */
    public final View f32880c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f32881d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f32882e;

    public q(@NonNull View view) {
        this.f32880c = view;
    }

    public final boolean a(float f10, float f11, boolean z10) {
        ViewParent f12;
        if (!this.f32881d || (f12 = f(0)) == null) {
            return false;
        }
        try {
            return m0.a(f12, this.f32880c, f10, f11, z10);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + f12 + " does not implement interface method onNestedFling", e10);
            return false;
        }
    }

    public final boolean b(float f10, float f11) {
        ViewParent f12;
        if (!this.f32881d || (f12 = f(0)) == null) {
            return false;
        }
        try {
            return m0.b(f12, this.f32880c, f10, f11);
        } catch (AbstractMethodError e10) {
            Log.e("ViewParentCompat", "ViewParent " + f12 + " does not implement interface method onNestedPreFling", e10);
            return false;
        }
    }

    public final boolean c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        ViewParent f10;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.f32881d || (f10 = f(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f32880c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f32882e == null) {
                this.f32882e = new int[2];
            }
            iArr3 = this.f32882e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view2 = this.f32880c;
        if (f10 instanceof r) {
            ((r) f10).o(view2, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                m0.c(f10, view2, i10, i11, iArr3);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + f10 + " does not implement interface method onNestedPreScroll", e10);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        if (iArr3[0] == 0 && iArr3[1] == 0) {
            return false;
        }
        return true;
    }

    public final void d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public final boolean e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent f10;
        int i15;
        int i16;
        int[] iArr3;
        if (!this.f32881d || (f10 = f(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f32880c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            if (this.f32882e == null) {
                this.f32882e = new int[2];
            }
            int[] iArr4 = this.f32882e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view2 = this.f32880c;
        if (f10 instanceof s) {
            ((s) f10).j(view2, i10, i11, i12, i13, i14, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i12;
            iArr3[1] = iArr3[1] + i13;
            if (f10 instanceof r) {
                ((r) f10).k(view2, i10, i11, i12, i13, i14);
            } else if (i14 == 0) {
                try {
                    m0.d(f10, view2, i10, i11, i12, i13);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewParentCompat", "ViewParent " + f10 + " does not implement interface method onNestedScroll", e10);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    public final ViewParent f(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return this.f32879b;
        }
        return this.f32878a;
    }

    public final boolean g(int i10, int i11) {
        boolean z10;
        boolean f10;
        if (f(i11) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        if (this.f32881d) {
            View view = this.f32880c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z11 = parent instanceof r;
                if (z11) {
                    f10 = ((r) parent).l(view2, view, i10, i11);
                } else {
                    if (i11 == 0) {
                        try {
                            f10 = m0.f(parent, view2, view, i10);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e10);
                        }
                    }
                    f10 = false;
                }
                if (f10) {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            this.f32879b = parent;
                        }
                    } else {
                        this.f32878a = parent;
                    }
                    if (z11) {
                        ((r) parent).m(view2, view, i10, i11);
                    } else if (i11 == 0) {
                        try {
                            m0.e(parent, view2, view, i10);
                        } catch (AbstractMethodError e11) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e11);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
        }
        return false;
    }

    public final void h(int i10) {
        ViewParent f10 = f(i10);
        if (f10 != null) {
            boolean z10 = f10 instanceof r;
            View view = this.f32880c;
            if (z10) {
                ((r) f10).n(view, i10);
            } else if (i10 == 0) {
                try {
                    m0.g(f10, view);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewParentCompat", "ViewParent " + f10 + " does not implement interface method onStopNestedScroll", e10);
                }
            }
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f32879b = null;
                    return;
                }
                return;
            }
            this.f32878a = null;
        }
    }
}
