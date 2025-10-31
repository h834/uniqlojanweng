package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import com.uniqlo.sg.catalogue.R;
import i.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import v0.e0;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements v0.h {
    public int A;
    public r0 B;
    public int C;
    public int D;
    public final int E;
    public CharSequence F;
    public CharSequence G;
    public ColorStateList H;
    public ColorStateList I;
    public boolean J;
    public boolean K;
    public final ArrayList<View> L;
    public final ArrayList<View> M;
    public final int[] N;
    public final v0.k O;
    public ArrayList<MenuItem> P;
    public h Q;
    public final a R;
    public b1 S;
    public androidx.appcompat.widget.c T;
    public f U;
    public j.a V;
    public f.a W;

    /* renamed from: a, reason: collision with root package name */
    public ActionMenuView f2456a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f2457a0;

    /* renamed from: b, reason: collision with root package name */
    public AppCompatTextView f2458b;

    /* renamed from: b0, reason: collision with root package name */
    public OnBackInvokedCallback f2459b0;

    /* renamed from: c, reason: collision with root package name */
    public AppCompatTextView f2460c;

    /* renamed from: c0, reason: collision with root package name */
    public OnBackInvokedDispatcher f2461c0;

    /* renamed from: d, reason: collision with root package name */
    public m f2462d;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f2463d0;

    /* renamed from: e, reason: collision with root package name */
    public AppCompatImageView f2464e;
    public final b e0;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f2465f;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f2466i;

    /* renamed from: p, reason: collision with root package name */
    public m f2467p;

    /* renamed from: q, reason: collision with root package name */
    public View f2468q;

    /* renamed from: r, reason: collision with root package name */
    public Context f2469r;

    /* renamed from: s, reason: collision with root package name */
    public int f2470s;

    /* renamed from: t, reason: collision with root package name */
    public int f2471t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f2472v;

    /* renamed from: w, reason: collision with root package name */
    public final int f2473w;

    /* renamed from: x, reason: collision with root package name */
    public int f2474x;

    /* renamed from: y, reason: collision with root package name */
    public int f2475y;

    /* renamed from: z, reason: collision with root package name */
    public int f2476z;

    /* loaded from: classes.dex */
    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.c cVar;
            ActionMenuView actionMenuView = Toolbar.this.f2456a;
            if (actionMenuView != null && (cVar = actionMenuView.B) != null) {
                cVar.l();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements f.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
            f.a aVar = Toolbar.this.W;
            if (aVar != null && aVar.a(fVar, menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
            boolean z10;
            Toolbar toolbar = Toolbar.this;
            androidx.appcompat.widget.c cVar = toolbar.f2456a.B;
            if (cVar != null && cVar.i()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Iterator<v0.m> it = toolbar.O.f32867b.iterator();
                while (it.hasNext()) {
                    it.next().d(fVar);
                }
            }
            f.a aVar = toolbar.W;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.appcompat.view.menu.h hVar;
            f fVar = Toolbar.this.U;
            if (fVar == null) {
                hVar = null;
            } else {
                hVar = fVar.f2482b;
            }
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        public static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        public static OnBackInvokedCallback b(@NonNull Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new androidx.activity.v(runnable, 1);
        }

        public static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        public static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* loaded from: classes.dex */
    public interface h {
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static g g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof a.C0229a) {
            return new g((a.C0229a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new g((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new g(layoutParams);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new m.f(getContext());
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return v0.g.b(marginLayoutParams) + v0.g.c(marginLayoutParams);
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i10, ArrayList arrayList) {
        boolean z10;
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if (e0.e.d(this) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, e0.e.d(this));
        arrayList.clear();
        if (z10) {
            for (int i11 = childCount - 1; i11 >= 0; i11--) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f2484b == 0 && r(childAt)) {
                    int i12 = gVar.f16588a;
                    WeakHashMap<View, v0.p0> weakHashMap2 = v0.e0.f32846a;
                    int d5 = e0.e.d(this);
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, d5) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = d5 == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f2484b == 0 && r(childAt2)) {
                int i14 = gVar2.f16588a;
                WeakHashMap<View, v0.p0> weakHashMap3 = v0.e0.f32846a;
                int d10 = e0.e.d(this);
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i14, d10) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = d10 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // v0.h
    public final void addMenuProvider(@NonNull v0.m mVar) {
        v0.k kVar = this.O;
        kVar.f32867b.add(mVar);
        kVar.f32866a.run();
    }

    public final void b(View view, boolean z10) {
        g gVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVar = new g();
        } else if (!checkLayoutParams(layoutParams)) {
            gVar = g(layoutParams);
        } else {
            gVar = (g) layoutParams;
        }
        gVar.f2484b = 1;
        if (z10 && this.f2468q != null) {
            view.setLayoutParams(gVar);
            this.M.add(view);
        } else {
            addView(view, gVar);
        }
    }

    public final void c() {
        if (this.f2467p == null) {
            m mVar = new m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f2467p = mVar;
            mVar.setImageDrawable(this.f2465f);
            this.f2467p.setContentDescription(this.f2466i);
            g gVar = new g();
            gVar.f16588a = (this.f2472v & 112) | 8388611;
            gVar.f2484b = 2;
            this.f2467p.setLayoutParams(gVar);
            this.f2467p.setOnClickListener(new d());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof g)) {
            return true;
        }
        return false;
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.f2456a;
        if (actionMenuView.f2335x == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.U == null) {
                this.U = new f();
            }
            this.f2456a.setExpandedActionViewsExclusive(true);
            fVar.b(this.U, this.f2469r);
            s();
        }
    }

    public final void e() {
        if (this.f2456a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f2456a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2470s);
            this.f2456a.setOnMenuItemClickListener(this.R);
            ActionMenuView actionMenuView2 = this.f2456a;
            j.a aVar = this.V;
            c cVar = new c();
            actionMenuView2.C = aVar;
            actionMenuView2.D = cVar;
            g gVar = new g();
            gVar.f16588a = (this.f2472v & 112) | 8388613;
            this.f2456a.setLayoutParams(gVar);
            b(this.f2456a, false);
        }
    }

    public final void f() {
        if (this.f2462d == null) {
            this.f2462d = new m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            g gVar = new g();
            gVar.f16588a = (this.f2472v & 112) | 8388611;
            this.f2462d.setLayoutParams(gVar);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        m mVar = this.f2467p;
        if (mVar != null) {
            return mVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        m mVar = this.f2467p;
        if (mVar != null) {
            return mVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        r0 r0Var = this.B;
        if (r0Var != null) {
            if (r0Var.f2684g) {
                return r0Var.f2678a;
            }
            return r0Var.f2679b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.D;
        if (i10 == Integer.MIN_VALUE) {
            return getContentInsetEnd();
        }
        return i10;
    }

    public int getContentInsetLeft() {
        r0 r0Var = this.B;
        if (r0Var != null) {
            return r0Var.f2678a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        r0 r0Var = this.B;
        if (r0Var != null) {
            return r0Var.f2679b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        r0 r0Var = this.B;
        if (r0Var != null) {
            if (r0Var.f2684g) {
                return r0Var.f2679b;
            }
            return r0Var.f2678a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.C;
        if (i10 == Integer.MIN_VALUE) {
            return getContentInsetStart();
        }
        return i10;
    }

    public int getCurrentContentInsetEnd() {
        boolean z10;
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.f2456a;
        if (actionMenuView != null && (fVar = actionMenuView.f2335x) != null && fVar.hasVisibleItems()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return Math.max(getContentInsetEnd(), Math.max(this.D, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if (e0.e.d(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if (e0.e.d(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.C, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f2464e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f2464e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.f2456a.getMenu();
    }

    public View getNavButtonView() {
        return this.f2462d;
    }

    public CharSequence getNavigationContentDescription() {
        m mVar = this.f2462d;
        if (mVar != null) {
            return mVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        m mVar = this.f2462d;
        if (mVar != null) {
            return mVar.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.T;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.f2456a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f2469r;
    }

    public int getPopupTheme() {
        return this.f2470s;
    }

    public CharSequence getSubtitle() {
        return this.G;
    }

    public final TextView getSubtitleTextView() {
        return this.f2460c;
    }

    public CharSequence getTitle() {
        return this.F;
    }

    public int getTitleMarginBottom() {
        return this.A;
    }

    public int getTitleMarginEnd() {
        return this.f2475y;
    }

    public int getTitleMarginStart() {
        return this.f2474x;
    }

    public int getTitleMarginTop() {
        return this.f2476z;
    }

    public final TextView getTitleTextView() {
        return this.f2458b;
    }

    public c0 getWrapper() {
        if (this.S == null) {
            this.S = new b1(this, true);
        }
        return this.S;
    }

    public final int h(View view, int i10) {
        int i11;
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i10 > 0) {
            i11 = (measuredHeight - i10) / 2;
        } else {
            i11 = 0;
        }
        int i12 = gVar.f16588a & 112;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.E & 112;
        }
        if (i12 != 48) {
            if (i12 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i13 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                if (i13 < i14) {
                    i13 = i14;
                } else {
                    int i15 = (((height - paddingBottom) - measuredHeight) - i13) - paddingTop;
                    int i16 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    if (i15 < i16) {
                        i13 = Math.max(0, i13 - (i16 - i15));
                    }
                }
                return paddingTop + i13;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        return getPaddingTop() - i11;
    }

    public void k(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public final void l() {
        Iterator<MenuItem> it = this.P.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator<v0.m> it2 = this.O.f32867b.iterator();
        while (it2.hasNext()) {
            it2.next().c(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.P = currentMenuItems2;
    }

    public final boolean m(View view) {
        if (view.getParent() != this && !this.M.contains(view)) {
            return false;
        }
        return true;
    }

    public final int n(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int h10 = h(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, h10, max + measuredWidth, view.getMeasuredHeight() + h10);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin + max;
    }

    public final int o(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int h10 = h(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, h10, max, view.getMeasuredHeight() + h10);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.e0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.K = false;
        }
        if (!this.K) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.K = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.K = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0292 A[LOOP:0: B:40:0x0290->B:41:0x0292, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ae A[LOOP:1: B:44:0x02ac->B:45:0x02ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02cd A[LOOP:2: B:48:0x02cb->B:49:0x02cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x031b A[LOOP:3: B:57:0x0319->B:58:0x031b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        int i14;
        int i15;
        int i16;
        boolean r10;
        boolean r11;
        int i17;
        int i18;
        int i19;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        boolean z12;
        int i20;
        int i21;
        int i22;
        int paddingTop;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int i29;
        int i30;
        int size2;
        int i31;
        int size3;
        int i32;
        int i33;
        int i34;
        int size4;
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if (e0.e.d(this) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i35 = width - paddingRight;
        int[] iArr = this.N;
        iArr[1] = 0;
        iArr[0] = 0;
        int d5 = e0.d.d(this);
        if (d5 >= 0) {
            i14 = Math.min(d5, i13 - i11);
        } else {
            i14 = 0;
        }
        if (r(this.f2462d)) {
            if (z11) {
                i16 = o(this.f2462d, i35, i14, iArr);
                i15 = paddingLeft;
                if (r(this.f2467p)) {
                    if (z11) {
                        i16 = o(this.f2467p, i16, i14, iArr);
                    } else {
                        i15 = n(this.f2467p, i15, i14, iArr);
                    }
                }
                if (r(this.f2456a)) {
                    if (z11) {
                        i15 = n(this.f2456a, i15, i14, iArr);
                    } else {
                        i16 = o(this.f2456a, i16, i14, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i15);
                iArr[1] = Math.max(0, currentContentInsetRight - (i35 - i16));
                int max = Math.max(i15, currentContentInsetLeft);
                int min = Math.min(i16, i35 - currentContentInsetRight);
                if (r(this.f2468q)) {
                    if (z11) {
                        min = o(this.f2468q, min, i14, iArr);
                    } else {
                        max = n(this.f2468q, max, i14, iArr);
                    }
                }
                if (r(this.f2464e)) {
                    if (z11) {
                        min = o(this.f2464e, min, i14, iArr);
                    } else {
                        max = n(this.f2464e, max, i14, iArr);
                    }
                }
                r10 = r(this.f2458b);
                r11 = r(this.f2460c);
                if (!r10) {
                    g gVar = (g) this.f2458b.getLayoutParams();
                    i17 = paddingRight;
                    i18 = this.f2458b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin + 0;
                } else {
                    i17 = paddingRight;
                    i18 = 0;
                }
                if (!r11) {
                    g gVar2 = (g) this.f2460c.getLayoutParams();
                    i19 = width;
                    i18 += this.f2460c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).topMargin + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin;
                } else {
                    i19 = width;
                }
                if (r10 && !r11) {
                    i21 = paddingLeft;
                    i22 = i14;
                } else {
                    if (!r10) {
                        appCompatTextView = this.f2458b;
                    } else {
                        appCompatTextView = this.f2460c;
                    }
                    if (!r11) {
                        appCompatTextView2 = this.f2460c;
                    } else {
                        appCompatTextView2 = this.f2458b;
                    }
                    g gVar3 = (g) appCompatTextView.getLayoutParams();
                    g gVar4 = (g) appCompatTextView2.getLayoutParams();
                    if ((!r10 && this.f2458b.getMeasuredWidth() > 0) || (r11 && this.f2460c.getMeasuredWidth() > 0)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    i20 = this.E & 112;
                    i21 = paddingLeft;
                    if (i20 == 48) {
                        if (i20 != 80) {
                            int i36 = (((height - paddingTop2) - paddingBottom) - i18) / 2;
                            i22 = i14;
                            int i37 = ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f2476z;
                            if (i36 < i37) {
                                i36 = i37;
                            } else {
                                int i38 = (((height - paddingBottom) - i18) - i36) - paddingTop2;
                                int i39 = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
                                int i40 = this.A;
                                if (i38 < i39 + i40) {
                                    i36 = Math.max(0, i36 - ((((ViewGroup.MarginLayoutParams) gVar4).bottomMargin + i40) - i38));
                                }
                            }
                            paddingTop = paddingTop2 + i36;
                        } else {
                            i22 = i14;
                            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin) - this.A) - i18;
                        }
                    } else {
                        i22 = i14;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f2476z;
                    }
                    if (!z11) {
                        if (z12) {
                            i26 = this.f2474x;
                        } else {
                            i26 = 0;
                        }
                        int i41 = i26 - iArr[1];
                        min -= Math.max(0, i41);
                        iArr[1] = Math.max(0, -i41);
                        if (r10) {
                            g gVar5 = (g) this.f2458b.getLayoutParams();
                            int measuredWidth = min - this.f2458b.getMeasuredWidth();
                            int measuredHeight = this.f2458b.getMeasuredHeight() + paddingTop;
                            this.f2458b.layout(measuredWidth, paddingTop, min, measuredHeight);
                            i27 = measuredWidth - this.f2475y;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                        } else {
                            i27 = min;
                        }
                        if (r11) {
                            int i42 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f2460c.getLayoutParams())).topMargin;
                            this.f2460c.layout(min - this.f2460c.getMeasuredWidth(), i42, min, this.f2460c.getMeasuredHeight() + i42);
                            i28 = min - this.f2475y;
                        } else {
                            i28 = min;
                        }
                        if (z12) {
                            min = Math.min(i27, i28);
                        }
                    } else {
                        if (z12) {
                            i23 = this.f2474x;
                        } else {
                            i23 = 0;
                        }
                        int i43 = i23 - iArr[0];
                        max += Math.max(0, i43);
                        iArr[0] = Math.max(0, -i43);
                        if (r10) {
                            g gVar6 = (g) this.f2458b.getLayoutParams();
                            int measuredWidth2 = this.f2458b.getMeasuredWidth() + max;
                            int measuredHeight2 = this.f2458b.getMeasuredHeight() + paddingTop;
                            this.f2458b.layout(max, paddingTop, measuredWidth2, measuredHeight2);
                            i24 = measuredWidth2 + this.f2475y;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                        } else {
                            i24 = max;
                        }
                        if (r11) {
                            int i44 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f2460c.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f2460c.getMeasuredWidth() + max;
                            this.f2460c.layout(max, i44, measuredWidth3, this.f2460c.getMeasuredHeight() + i44);
                            i25 = measuredWidth3 + this.f2475y;
                        } else {
                            i25 = max;
                        }
                        if (z12) {
                            max = Math.max(i24, i25);
                        }
                    }
                }
                ArrayList<View> arrayList = this.L;
                a(3, arrayList);
                size = arrayList.size();
                i29 = max;
                for (i30 = 0; i30 < size; i30++) {
                    i29 = n(arrayList.get(i30), i29, i22, iArr);
                }
                int i45 = i22;
                a(5, arrayList);
                size2 = arrayList.size();
                for (i31 = 0; i31 < size2; i31++) {
                    min = o(arrayList.get(i31), min, i45, iArr);
                }
                a(1, arrayList);
                int i46 = iArr[0];
                int i47 = iArr[1];
                size3 = arrayList.size();
                int i48 = i46;
                i32 = 0;
                int i49 = 0;
                while (i32 < size3) {
                    View view = arrayList.get(i32);
                    g gVar7 = (g) view.getLayoutParams();
                    int i50 = ((ViewGroup.MarginLayoutParams) gVar7).leftMargin - i48;
                    int i51 = ((ViewGroup.MarginLayoutParams) gVar7).rightMargin - i47;
                    int max2 = Math.max(0, i50);
                    int max3 = Math.max(0, i51);
                    int max4 = Math.max(0, -i50);
                    int max5 = Math.max(0, -i51);
                    i49 += view.getMeasuredWidth() + max2 + max3;
                    i32++;
                    i47 = max5;
                    i48 = max4;
                }
                i34 = ((((i19 - i21) - i17) / 2) + i21) - (i49 / 2);
                int i52 = i49 + i34;
                if (i34 >= i29) {
                    if (i52 > min) {
                        i29 = i34 - (i52 - min);
                    } else {
                        i29 = i34;
                    }
                }
                size4 = arrayList.size();
                for (i33 = 0; i33 < size4; i33++) {
                    i29 = n(arrayList.get(i33), i29, i45, iArr);
                }
                arrayList.clear();
            }
            i15 = n(this.f2462d, paddingLeft, i14, iArr);
        } else {
            i15 = paddingLeft;
        }
        i16 = i35;
        if (r(this.f2467p)) {
        }
        if (r(this.f2456a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i15);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - i16));
        int max6 = Math.max(i15, currentContentInsetLeft2);
        int min2 = Math.min(i16, i35 - currentContentInsetRight2);
        if (r(this.f2468q)) {
        }
        if (r(this.f2464e)) {
        }
        r10 = r(this.f2458b);
        r11 = r(this.f2460c);
        if (!r10) {
        }
        if (!r11) {
        }
        if (r10) {
        }
        if (!r10) {
        }
        if (!r11) {
        }
        g gVar32 = (g) appCompatTextView.getLayoutParams();
        g gVar42 = (g) appCompatTextView2.getLayoutParams();
        if (!r10) {
        }
        z12 = false;
        i20 = this.E & 112;
        i21 = paddingLeft;
        if (i20 == 48) {
        }
        if (!z11) {
        }
        ArrayList<View> arrayList2 = this.L;
        a(3, arrayList2);
        size = arrayList2.size();
        i29 = max6;
        while (i30 < size) {
        }
        int i452 = i22;
        a(5, arrayList2);
        size2 = arrayList2.size();
        while (i31 < size2) {
        }
        a(1, arrayList2);
        int i462 = iArr[0];
        int i472 = iArr[1];
        size3 = arrayList2.size();
        int i482 = i462;
        i32 = 0;
        int i492 = 0;
        while (i32 < size3) {
        }
        i34 = ((((i19 - i21) - i17) / 2) + i21) - (i492 / 2);
        int i522 = i492 + i34;
        if (i34 >= i29) {
        }
        size4 = arrayList2.size();
        while (i33 < size4) {
        }
        arrayList2.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0284  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        boolean a10 = g1.a(this);
        int i19 = !a10 ? 1 : 0;
        int i20 = 0;
        if (r(this.f2462d)) {
            q(this.f2462d, i10, 0, i11, this.f2473w);
            i12 = i(this.f2462d) + this.f2462d.getMeasuredWidth();
            i13 = Math.max(0, j(this.f2462d) + this.f2462d.getMeasuredHeight());
            i14 = View.combineMeasuredStates(0, this.f2462d.getMeasuredState());
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (r(this.f2467p)) {
            q(this.f2467p, i10, 0, i11, this.f2473w);
            i12 = i(this.f2467p) + this.f2467p.getMeasuredWidth();
            i13 = Math.max(i13, j(this.f2467p) + this.f2467p.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.f2467p.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i12) + 0;
        int max2 = Math.max(0, currentContentInsetStart - i12);
        int[] iArr = this.N;
        iArr[a10 ? 1 : 0] = max2;
        if (r(this.f2456a)) {
            q(this.f2456a, i10, max, i11, this.f2473w);
            i15 = i(this.f2456a) + this.f2456a.getMeasuredWidth();
            i13 = Math.max(i13, j(this.f2456a) + this.f2456a.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.f2456a.getMeasuredState());
        } else {
            i15 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i15);
        iArr[i19] = Math.max(0, currentContentInsetEnd - i15);
        if (r(this.f2468q)) {
            max3 += p(this.f2468q, i10, max3, i11, 0, iArr);
            i13 = Math.max(i13, j(this.f2468q) + this.f2468q.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.f2468q.getMeasuredState());
        }
        if (r(this.f2464e)) {
            max3 += p(this.f2464e, i10, max3, i11, 0, iArr);
            i13 = Math.max(i13, j(this.f2464e) + this.f2464e.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.f2464e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (((g) childAt.getLayoutParams()).f2484b == 0 && r(childAt)) {
                max3 += p(childAt, i10, max3, i11, 0, iArr);
                i13 = Math.max(i13, j(childAt) + childAt.getMeasuredHeight());
                i14 = View.combineMeasuredStates(i14, childAt.getMeasuredState());
            }
        }
        int i22 = this.f2476z + this.A;
        int i23 = this.f2474x + this.f2475y;
        if (r(this.f2458b)) {
            p(this.f2458b, i10, max3 + i23, i11, i22, iArr);
            int i24 = i(this.f2458b) + this.f2458b.getMeasuredWidth();
            i16 = j(this.f2458b) + this.f2458b.getMeasuredHeight();
            i17 = View.combineMeasuredStates(i14, this.f2458b.getMeasuredState());
            i18 = i24;
        } else {
            i16 = 0;
            i17 = i14;
            i18 = 0;
        }
        if (r(this.f2460c)) {
            i18 = Math.max(i18, p(this.f2460c, i10, max3 + i23, i11, i16 + i22, iArr));
            i16 += j(this.f2460c) + this.f2460c.getMeasuredHeight();
            i17 = View.combineMeasuredStates(i17, this.f2460c.getMeasuredState());
        }
        int max4 = Math.max(i13, i16);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max3 + i18, getSuggestedMinimumWidth()), i10, (-16777216) & i17);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, i17 << 16);
        if (this.f2457a0) {
            int childCount2 = getChildCount();
            for (int i25 = 0; i25 < childCount2; i25++) {
                View childAt2 = getChildAt(i25);
                if (!r(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            z10 = true;
            if (!z10) {
                i20 = resolveSizeAndState2;
            }
            setMeasuredDimension(resolveSizeAndState, i20);
        }
        z10 = false;
        if (!z10) {
        }
        setMeasuredDimension(resolveSizeAndState, i20);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        androidx.appcompat.view.menu.f fVar;
        MenuItem findItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.f13459a);
        ActionMenuView actionMenuView = this.f2456a;
        if (actionMenuView != null) {
            fVar = actionMenuView.f2335x;
        } else {
            fVar = null;
        }
        int i10 = iVar.f2485c;
        if (i10 != 0 && this.U != null && fVar != null && (findItem = fVar.findItem(i10)) != null) {
            findItem.expandActionView();
        }
        if (iVar.f2486d) {
            b bVar = this.e0;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.B == null) {
            this.B = new r0();
        }
        r0 r0Var = this.B;
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        if (z10 != r0Var.f2684g) {
            r0Var.f2684g = z10;
            if (r0Var.h) {
                if (z10) {
                    int i11 = r0Var.f2681d;
                    if (i11 == Integer.MIN_VALUE) {
                        i11 = r0Var.f2682e;
                    }
                    r0Var.f2678a = i11;
                    int i12 = r0Var.f2680c;
                    if (i12 == Integer.MIN_VALUE) {
                        i12 = r0Var.f2683f;
                    }
                    r0Var.f2679b = i12;
                    return;
                }
                int i13 = r0Var.f2680c;
                if (i13 == Integer.MIN_VALUE) {
                    i13 = r0Var.f2682e;
                }
                r0Var.f2678a = i13;
                int i14 = r0Var.f2681d;
                if (i14 == Integer.MIN_VALUE) {
                    i14 = r0Var.f2683f;
                }
                r0Var.f2679b = i14;
                return;
            }
            r0Var.f2678a = r0Var.f2682e;
            r0Var.f2679b = r0Var.f2683f;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z10;
        androidx.appcompat.view.menu.h hVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.U;
        if (fVar != null && (hVar = fVar.f2482b) != null) {
            iVar.f2485c = hVar.f2239a;
        }
        ActionMenuView actionMenuView = this.f2456a;
        boolean z11 = false;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.B;
            if (cVar != null && cVar.i()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                z11 = true;
            }
        }
        iVar.f2486d = z11;
        return iVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.J = false;
        }
        if (!this.J) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.J = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.J = false;
        }
        return true;
    }

    public final int p(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + max + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void q(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override // v0.h
    public final void removeMenuProvider(@NonNull v0.m mVar) {
        this.O.a(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s() {
        boolean z10;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a10 = e.a(this);
            f fVar = this.U;
            int i10 = 1;
            boolean z11 = false;
            if (fVar != null && fVar.f2482b != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && a10 != null) {
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                if (e0.g.b(this) && this.f2463d0) {
                    z11 = true;
                }
            }
            if (z11 && this.f2461c0 == null) {
                if (this.f2459b0 == null) {
                    this.f2459b0 = e.b(new androidx.activity.n(this, i10));
                }
                e.c(a10, this.f2459b0);
                this.f2461c0 = a10;
                return;
            }
            if (!z11 && (onBackInvokedDispatcher = this.f2461c0) != null) {
                e.d(onBackInvokedDispatcher, this.f2459b0);
                this.f2461c0 = null;
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f2463d0 != z10) {
            this.f2463d0 = z10;
            s();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(j.a.a(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f2457a0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.D) {
            this.D = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.C) {
            this.C = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(j.a.a(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(j.a.a(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f2462d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.Q = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.f2456a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f2470s != i10) {
            this.f2470s = i10;
            if (i10 == 0) {
                this.f2469r = getContext();
            } else {
                this.f2469r = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.A = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f2475y = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f2474x = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f2476z = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* loaded from: classes.dex */
    public static class g extends a.C0229a {

        /* renamed from: b, reason: collision with root package name */
        public int f2484b;

        public g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2484b = 0;
        }

        public g() {
            this.f2484b = 0;
            this.f16588a = 8388627;
        }

        public g(g gVar) {
            super((a.C0229a) gVar);
            this.f2484b = 0;
            this.f2484b = gVar.f2484b;
        }

        public g(a.C0229a c0229a) {
            super(c0229a);
            this.f2484b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2484b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2484b = 0;
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.E = 8388627;
        this.L = new ArrayList<>();
        this.M = new ArrayList<>();
        this.N = new int[2];
        this.O = new v0.k(new androidx.activity.e(this, 2));
        this.P = new ArrayList<>();
        this.R = new a();
        this.e0 = new b();
        Context context2 = getContext();
        int[] iArr = mp.t.Y;
        z0 m4 = z0.m(context2, attributeSet, iArr, R.attr.toolbarStyle);
        v0.e0.l(this, context, iArr, attributeSet, m4.f2766b, R.attr.toolbarStyle);
        this.f2471t = m4.i(28, 0);
        this.u = m4.i(19, 0);
        TypedArray typedArray = m4.f2766b;
        this.E = typedArray.getInteger(0, 8388627);
        this.f2472v = typedArray.getInteger(2, 48);
        int c10 = m4.c(22, 0);
        c10 = m4.l(27) ? m4.c(27, c10) : c10;
        this.A = c10;
        this.f2476z = c10;
        this.f2475y = c10;
        this.f2474x = c10;
        int c11 = m4.c(25, -1);
        if (c11 >= 0) {
            this.f2474x = c11;
        }
        int c12 = m4.c(24, -1);
        if (c12 >= 0) {
            this.f2475y = c12;
        }
        int c13 = m4.c(26, -1);
        if (c13 >= 0) {
            this.f2476z = c13;
        }
        int c14 = m4.c(23, -1);
        if (c14 >= 0) {
            this.A = c14;
        }
        this.f2473w = m4.d(13, -1);
        int c15 = m4.c(9, Integer.MIN_VALUE);
        int c16 = m4.c(5, Integer.MIN_VALUE);
        int d5 = m4.d(7, 0);
        int d10 = m4.d(8, 0);
        if (this.B == null) {
            this.B = new r0();
        }
        r0 r0Var = this.B;
        r0Var.h = false;
        if (d5 != Integer.MIN_VALUE) {
            r0Var.f2682e = d5;
            r0Var.f2678a = d5;
        }
        if (d10 != Integer.MIN_VALUE) {
            r0Var.f2683f = d10;
            r0Var.f2679b = d10;
        }
        if (c15 != Integer.MIN_VALUE || c16 != Integer.MIN_VALUE) {
            r0Var.a(c15, c16);
        }
        this.C = m4.c(10, Integer.MIN_VALUE);
        this.D = m4.c(6, Integer.MIN_VALUE);
        this.f2465f = m4.e(4);
        this.f2466i = m4.k(3);
        CharSequence k10 = m4.k(21);
        if (!TextUtils.isEmpty(k10)) {
            setTitle(k10);
        }
        CharSequence k11 = m4.k(18);
        if (!TextUtils.isEmpty(k11)) {
            setSubtitle(k11);
        }
        this.f2469r = getContext();
        setPopupTheme(m4.i(17, 0));
        Drawable e10 = m4.e(16);
        if (e10 != null) {
            setNavigationIcon(e10);
        }
        CharSequence k12 = m4.k(15);
        if (!TextUtils.isEmpty(k12)) {
            setNavigationContentDescription(k12);
        }
        Drawable e11 = m4.e(11);
        if (e11 != null) {
            setLogo(e11);
        }
        CharSequence k13 = m4.k(12);
        if (!TextUtils.isEmpty(k13)) {
            setLogoDescription(k13);
        }
        if (m4.l(29)) {
            setTitleTextColor(m4.b(29));
        }
        if (m4.l(20)) {
            setSubtitleTextColor(m4.b(20));
        }
        if (m4.l(14)) {
            k(m4.i(14, 0));
        }
        m4.n();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        m mVar = this.f2467p;
        if (mVar != null) {
            mVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f2467p.setImageDrawable(drawable);
        } else {
            m mVar = this.f2467p;
            if (mVar != null) {
                mVar.setImageDrawable(this.f2465f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f2464e == null) {
                this.f2464e = new AppCompatImageView(getContext(), null);
            }
            if (!m(this.f2464e)) {
                b(this.f2464e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f2464e;
            if (appCompatImageView != null && m(appCompatImageView)) {
                removeView(this.f2464e);
                this.M.remove(this.f2464e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f2464e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f2464e == null) {
            this.f2464e = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f2464e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        m mVar = this.f2462d;
        if (mVar != null) {
            mVar.setContentDescription(charSequence);
            c1.a(this.f2462d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f2462d)) {
                b(this.f2462d, true);
            }
        } else {
            m mVar = this.f2462d;
            if (mVar != null && m(mVar)) {
                removeView(this.f2462d);
                this.M.remove(this.f2462d);
            }
        }
        m mVar2 = this.f2462d;
        if (mVar2 != null) {
            mVar2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f2460c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f2460c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2460c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.u;
                if (i10 != 0) {
                    this.f2460c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.I;
                if (colorStateList != null) {
                    this.f2460c.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2460c)) {
                b(this.f2460c, true);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f2460c;
            if (appCompatTextView2 != null && m(appCompatTextView2)) {
                removeView(this.f2460c);
                this.M.remove(this.f2460c);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f2460c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.G = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.I = colorStateList;
        AppCompatTextView appCompatTextView = this.f2460c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f2458b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f2458b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2458b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2471t;
                if (i10 != 0) {
                    this.f2458b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.H;
                if (colorStateList != null) {
                    this.f2458b.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2458b)) {
                b(this.f2458b, true);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f2458b;
            if (appCompatTextView2 != null && m(appCompatTextView2)) {
                removeView(this.f2458b);
                this.M.remove(this.f2458b);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f2458b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.F = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.H = colorStateList;
        AppCompatTextView appCompatTextView = this.f2458b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    /* loaded from: classes.dex */
    public static class i extends f1.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public int f2485c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f2486d;

        /* loaded from: classes.dex */
        public class a implements Parcelable.ClassLoaderCreator<i> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new i[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2485c = parcel.readInt();
            this.f2486d = parcel.readInt() != 0;
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f2485c);
            parcel.writeInt(this.f2486d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public class f implements androidx.appcompat.view.menu.j {

        /* renamed from: a, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f2481a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f2482b;

        public f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean f(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f2468q;
            if (callback instanceof m.b) {
                ((m.b) callback).onActionViewCollapsed();
            }
            toolbar.removeView(toolbar.f2468q);
            toolbar.removeView(toolbar.f2467p);
            toolbar.f2468q = null;
            ArrayList<View> arrayList = toolbar.M;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    toolbar.addView(arrayList.get(size));
                } else {
                    arrayList.clear();
                    this.f2482b = null;
                    toolbar.requestLayout();
                    hVar.C = false;
                    hVar.f2251n.p(false);
                    toolbar.s();
                    return true;
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final void g(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.f2481a;
            if (fVar2 != null && (hVar = this.f2482b) != null) {
                fVar2.d(hVar);
            }
            this.f2481a = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void h() {
            if (this.f2482b != null) {
                androidx.appcompat.view.menu.f fVar = this.f2481a;
                boolean z10 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            break;
                        }
                        if (this.f2481a.getItem(i10) == this.f2482b) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    }
                }
                if (!z10) {
                    f(this.f2482b);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean j(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean k(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f2467p.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2467p);
                }
                toolbar.addView(toolbar.f2467p);
            }
            View actionView = hVar.getActionView();
            toolbar.f2468q = actionView;
            this.f2482b = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f2468q);
                }
                g gVar = new g();
                gVar.f16588a = (toolbar.f2472v & 112) | 8388611;
                gVar.f2484b = 2;
                toolbar.f2468q.setLayoutParams(gVar);
                toolbar.addView(toolbar.f2468q);
            }
            int childCount = toolbar.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar.getChildAt(childCount);
                if (((g) childAt.getLayoutParams()).f2484b != 2 && childAt != toolbar.f2456a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.M.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.C = true;
            hVar.f2251n.p(false);
            KeyEvent.Callback callback = toolbar.f2468q;
            if (callback instanceof m.b) {
                ((m.b) callback).onActionViewExpanded();
            }
            toolbar.s();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
        }
    }
}
