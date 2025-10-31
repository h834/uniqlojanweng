package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: MenuPopupHelper.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2264a;

    /* renamed from: b, reason: collision with root package name */
    public final f f2265b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2266c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2267d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2268e;

    /* renamed from: f, reason: collision with root package name */
    public View f2269f;

    /* renamed from: g, reason: collision with root package name */
    public int f2270g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public j.a f2271i;

    /* renamed from: j, reason: collision with root package name */
    public n.d f2272j;

    /* renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2273k;

    /* renamed from: l, reason: collision with root package name */
    public final a f2274l;

    /* compiled from: MenuPopupHelper.java */
    /* loaded from: classes.dex */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    /* compiled from: MenuPopupHelper.java */
    /* loaded from: classes.dex */
    public static class b {
        public static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public i(@NonNull Context context, @NonNull f fVar, @NonNull View view, boolean z10) {
        this(R.attr.actionOverflowMenuStyle, 0, context, view, fVar, z10);
    }

    @NonNull
    public final n.d a() {
        boolean z10;
        n.d lVar;
        if (this.f2272j == null) {
            Context context = this.f2264a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            b.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                lVar = new androidx.appcompat.view.menu.b(this.f2264a, this.f2269f, this.f2267d, this.f2268e, this.f2266c);
            } else {
                Context context2 = this.f2264a;
                f fVar = this.f2265b;
                lVar = new l(this.f2267d, this.f2268e, context2, this.f2269f, fVar, this.f2266c);
            }
            lVar.l(this.f2265b);
            lVar.r(this.f2274l);
            lVar.n(this.f2269f);
            lVar.e(this.f2271i);
            lVar.o(this.h);
            lVar.p(this.f2270g);
            this.f2272j = lVar;
        }
        return this.f2272j;
    }

    public final boolean b() {
        n.d dVar = this.f2272j;
        if (dVar != null && dVar.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.f2272j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2273k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z10, boolean z11) {
        n.d a10 = a();
        a10.s(z11);
        if (z10) {
            int i12 = this.f2270g;
            View view = this.f2269f;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if ((Gravity.getAbsoluteGravity(i12, e0.e.d(view)) & 7) == 5) {
                i10 -= this.f2269f.getWidth();
            }
            a10.q(i10);
            a10.t(i11);
            int i13 = (int) ((this.f2264a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a10.f23814a = new Rect(i10 - i13, i11 - i13, i10 + i13, i11 + i13);
        }
        a10.b();
    }

    public i(int i10, int i11, @NonNull Context context, @NonNull View view, @NonNull f fVar, boolean z10) {
        this.f2270g = 8388611;
        this.f2274l = new a();
        this.f2264a = context;
        this.f2265b = fVar;
        this.f2269f = view;
        this.f2266c = z10;
        this.f2267d = i10;
        this.f2268e = i11;
    }
}
