package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import v0.e0;

/* compiled from: ListPopupWindow.java */
/* loaded from: classes.dex */
public class m0 implements n.f {
    public static final Method I;
    public static final Method J;
    public final Handler D;
    public Rect F;
    public boolean G;
    public final p H;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2635a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f2636b;

    /* renamed from: c, reason: collision with root package name */
    public i0 f2637c;

    /* renamed from: f, reason: collision with root package name */
    public int f2640f;

    /* renamed from: i, reason: collision with root package name */
    public int f2641i;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2643q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2644r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2645s;

    /* renamed from: v, reason: collision with root package name */
    public d f2647v;

    /* renamed from: w, reason: collision with root package name */
    public View f2648w;

    /* renamed from: x, reason: collision with root package name */
    public AdapterView.OnItemClickListener f2649x;

    /* renamed from: y, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f2650y;

    /* renamed from: d, reason: collision with root package name */
    public final int f2638d = -2;

    /* renamed from: e, reason: collision with root package name */
    public int f2639e = -2;

    /* renamed from: p, reason: collision with root package name */
    public final int f2642p = CloseCodes.PROTOCOL_ERROR;

    /* renamed from: t, reason: collision with root package name */
    public int f2646t = 0;
    public final int u = a.e.API_PRIORITY_OTHER;

    /* renamed from: z, reason: collision with root package name */
    public final g f2651z = new g();
    public final f A = new f();
    public final e B = new e();
    public final c C = new c();
    public final Rect E = new Rect();

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public static class a {
        public static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public static class b {
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        public static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i0 i0Var = m0.this.f2637c;
            if (i0Var != null) {
                i0Var.setListSelectionHidden(true);
                i0Var.requestLayout();
            }
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            m0 m0Var = m0.this;
            if (m0Var.a()) {
                m0Var.b();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            m0.this.dismiss();
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            p pVar;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            m0 m0Var = m0.this;
            if (action == 0 && (pVar = m0Var.H) != null && pVar.isShowing() && x10 >= 0) {
                p pVar2 = m0Var.H;
                if (x10 < pVar2.getWidth() && y10 >= 0 && y10 < pVar2.getHeight()) {
                    m0Var.D.postDelayed(m0Var.f2651z, 250L);
                    return false;
                }
            }
            if (action == 1) {
                m0Var.D.removeCallbacks(m0Var.f2651z);
                return false;
            }
            return false;
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m0 m0Var = m0.this;
            i0 i0Var = m0Var.f2637c;
            if (i0Var != null) {
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                if (e0.g.b(i0Var) && m0Var.f2637c.getCount() > m0Var.f2637c.getChildCount() && m0Var.f2637c.getChildCount() <= m0Var.u) {
                    m0Var.H.setInputMethodMode(2);
                    m0Var.b();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                I = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                J = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public m0(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f2635a = context;
        this.D = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.O, i10, i11);
        this.f2640f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f2641i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2643q = true;
        }
        obtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i10, i11);
        this.H = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // n.f
    public final boolean a() {
        return this.H.isShowing();
    }

    @Override // n.f
    public final void b() {
        int i10;
        boolean z10;
        int makeMeasureSpec;
        int i11;
        int i12;
        boolean z11;
        i0 i0Var;
        int i13;
        int i14;
        i0 i0Var2 = this.f2637c;
        p pVar = this.H;
        Context context = this.f2635a;
        if (i0Var2 == null) {
            i0 q10 = q(context, !this.G);
            this.f2637c = q10;
            q10.setAdapter(this.f2636b);
            this.f2637c.setOnItemClickListener(this.f2649x);
            this.f2637c.setFocusable(true);
            this.f2637c.setFocusableInTouchMode(true);
            this.f2637c.setOnItemSelectedListener(new l0(this));
            this.f2637c.setOnScrollListener(this.B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2650y;
            if (onItemSelectedListener != null) {
                this.f2637c.setOnItemSelectedListener(onItemSelectedListener);
            }
            pVar.setContentView(this.f2637c);
        }
        Drawable background = pVar.getBackground();
        int i15 = 0;
        Rect rect = this.E;
        if (background != null) {
            background.getPadding(rect);
            int i16 = rect.top;
            i10 = rect.bottom + i16;
            if (!this.f2643q) {
                this.f2641i = -i16;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        if (pVar.getInputMethodMode() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        int a10 = a.a(pVar, this.f2648w, this.f2641i, z10);
        int i17 = this.f2638d;
        if (i17 == -1) {
            i12 = a10 + i10;
        } else {
            int i18 = this.f2639e;
            if (i18 != -2) {
                if (i18 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int a11 = this.f2637c.a(makeMeasureSpec, a10 + 0);
            if (a11 > 0) {
                i11 = this.f2637c.getPaddingBottom() + this.f2637c.getPaddingTop() + i10 + 0;
            } else {
                i11 = 0;
            }
            i12 = a11 + i11;
        }
        if (pVar.getInputMethodMode() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        z0.i.d(pVar, this.f2642p);
        if (pVar.isShowing()) {
            View view = this.f2648w;
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            if (!e0.g.b(view)) {
                return;
            }
            int i19 = this.f2639e;
            if (i19 == -1) {
                i19 = -1;
            } else if (i19 == -2) {
                i19 = this.f2648w.getWidth();
            }
            if (i17 == -1) {
                if (z11) {
                    i17 = i12;
                } else {
                    i17 = -1;
                }
                if (z11) {
                    if (this.f2639e == -1) {
                        i14 = -1;
                    } else {
                        i14 = 0;
                    }
                    pVar.setWidth(i14);
                    pVar.setHeight(0);
                } else {
                    if (this.f2639e == -1) {
                        i15 = -1;
                    }
                    pVar.setWidth(i15);
                    pVar.setHeight(-1);
                }
            } else if (i17 == -2) {
                i17 = i12;
            }
            pVar.setOutsideTouchable(true);
            View view2 = this.f2648w;
            int i20 = this.f2640f;
            int i21 = this.f2641i;
            if (i19 < 0) {
                i19 = -1;
            }
            if (i17 < 0) {
                i13 = -1;
            } else {
                i13 = i17;
            }
            pVar.update(view2, i20, i21, i19, i13);
            return;
        }
        int i22 = this.f2639e;
        if (i22 == -1) {
            i22 = -1;
        } else if (i22 == -2) {
            i22 = this.f2648w.getWidth();
        }
        if (i17 == -1) {
            i17 = -1;
        } else if (i17 == -2) {
            i17 = i12;
        }
        pVar.setWidth(i22);
        pVar.setHeight(i17);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = I;
            if (method != null) {
                try {
                    method.invoke(pVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            b.b(pVar, true);
        }
        pVar.setOutsideTouchable(true);
        pVar.setTouchInterceptor(this.A);
        if (this.f2645s) {
            z0.i.c(pVar, this.f2644r);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = J;
            if (method2 != null) {
                try {
                    method2.invoke(pVar, this.F);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            b.a(pVar, this.F);
        }
        z0.h.a(pVar, this.f2648w, this.f2640f, this.f2641i, this.f2646t);
        this.f2637c.setSelection(-1);
        if ((!this.G || this.f2637c.isInTouchMode()) && (i0Var = this.f2637c) != null) {
            i0Var.setListSelectionHidden(true);
            i0Var.requestLayout();
        }
        if (!this.G) {
            this.D.post(this.C);
        }
    }

    public final int c() {
        return this.f2640f;
    }

    @Override // n.f
    public final void dismiss() {
        p pVar = this.H;
        pVar.dismiss();
        pVar.setContentView(null);
        this.f2637c = null;
        this.D.removeCallbacks(this.f2651z);
    }

    public final void e(int i10) {
        this.f2640f = i10;
    }

    public final Drawable h() {
        return this.H.getBackground();
    }

    @Override // n.f
    public final i0 i() {
        return this.f2637c;
    }

    public final void k(Drawable drawable) {
        this.H.setBackgroundDrawable(drawable);
    }

    public final void l(int i10) {
        this.f2641i = i10;
        this.f2643q = true;
    }

    public final int o() {
        if (!this.f2643q) {
            return 0;
        }
        return this.f2641i;
    }

    public void p(ListAdapter listAdapter) {
        d dVar = this.f2647v;
        if (dVar == null) {
            this.f2647v = new d();
        } else {
            ListAdapter listAdapter2 = this.f2636b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dVar);
            }
        }
        this.f2636b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2647v);
        }
        i0 i0Var = this.f2637c;
        if (i0Var != null) {
            i0Var.setAdapter(this.f2636b);
        }
    }

    @NonNull
    public i0 q(Context context, boolean z10) {
        return new i0(context, z10);
    }

    public final void r(int i10) {
        Drawable background = this.H.getBackground();
        if (background != null) {
            Rect rect = this.E;
            background.getPadding(rect);
            this.f2639e = rect.left + rect.right + i10;
            return;
        }
        this.f2639e = i10;
    }

    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class e implements AbsListView.OnScrollListener {
        public e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            boolean z10 = true;
            if (i10 == 1) {
                m0 m0Var = m0.this;
                if (m0Var.H.getInputMethodMode() != 2) {
                    z10 = false;
                }
                if (!z10 && m0Var.H.getContentView() != null) {
                    Handler handler = m0Var.D;
                    g gVar = m0Var.f2651z;
                    handler.removeCallbacks(gVar);
                    gVar.run();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
