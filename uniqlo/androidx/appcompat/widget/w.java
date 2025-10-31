package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import java.util.WeakHashMap;
import v0.e0;

/* compiled from: AppCompatSpinner.java */
/* loaded from: classes.dex */
public final class w extends Spinner {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f2712q = {R.attr.spinnerMode};

    /* renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.e f2713a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2714b;

    /* renamed from: c, reason: collision with root package name */
    public final v f2715c;

    /* renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f2716d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2717e;

    /* renamed from: f, reason: collision with root package name */
    public final i f2718f;

    /* renamed from: i, reason: collision with root package name */
    public int f2719i;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f2720p;

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            w wVar = w.this;
            if (!wVar.getInternalPopup().a()) {
                wVar.f2718f.n(c.b(wVar), c.a(wVar));
            }
            ViewTreeObserver viewTreeObserver = wVar.getViewTreeObserver();
            if (viewTreeObserver != null) {
                b.a(viewTreeObserver, this);
            }
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public static final class b {
        public static void a(@NonNull ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public static final class c {
        public static int a(@NonNull View view) {
            return view.getTextAlignment();
        }

        public static int b(@NonNull View view) {
            return view.getTextDirection();
        }

        public static void c(@NonNull View view, int i10) {
            view.setTextAlignment(i10);
        }

        public static void d(@NonNull View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public static final class d {
        public static void a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (!u0.b.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                themedSpinnerAdapter.setDropDownViewTheme(theme);
            }
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public class e implements i, DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public androidx.appcompat.app.b f2722a;

        /* renamed from: b, reason: collision with root package name */
        public ListAdapter f2723b;

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f2724c;

        public e() {
        }

        @Override // androidx.appcompat.widget.w.i
        public final boolean a() {
            androidx.appcompat.app.b bVar = this.f2722a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.w.i
        public final int c() {
            return 0;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void dismiss() {
            androidx.appcompat.app.b bVar = this.f2722a;
            if (bVar != null) {
                bVar.dismiss();
                this.f2722a = null;
            }
        }

        @Override // androidx.appcompat.widget.w.i
        public final void e(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.i
        public final CharSequence f() {
            return this.f2724c;
        }

        @Override // androidx.appcompat.widget.w.i
        public final Drawable h() {
            return null;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void j(CharSequence charSequence) {
            this.f2724c = charSequence;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void k(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.i
        public final void l(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.i
        public final void m(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.i
        public final void n(int i10, int i11) {
            if (this.f2723b == null) {
                return;
            }
            w wVar = w.this;
            b.a aVar = new b.a(wVar.getPopupContext());
            CharSequence charSequence = this.f2724c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            ListAdapter listAdapter = this.f2723b;
            int selectedItemPosition = wVar.getSelectedItemPosition();
            AlertController.b bVar = aVar.f2134a;
            bVar.f2124p = listAdapter;
            bVar.f2125q = this;
            bVar.f2128t = selectedItemPosition;
            bVar.f2127s = true;
            androidx.appcompat.app.b create = aVar.create();
            this.f2722a = create;
            AlertController.RecycleListView recycleListView = create.f2133f.f2089g;
            c.d(recycleListView, i10);
            c.c(recycleListView, i11);
            this.f2722a.show();
        }

        @Override // androidx.appcompat.widget.w.i
        public final int o() {
            return 0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            w wVar = w.this;
            wVar.setSelection(i10);
            if (wVar.getOnItemClickListener() != null) {
                wVar.performItemClick(null, i10, this.f2723b.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.w.i
        public final void p(ListAdapter listAdapter) {
            this.f2723b = listAdapter;
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public static class f implements ListAdapter, SpinnerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final SpinnerAdapter f2726a;

        /* renamed from: b, reason: collision with root package name */
        public final ListAdapter f2727b;

        public f(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f2726a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f2727b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    d.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof v0) {
                    v0 v0Var = (v0) spinnerAdapter;
                    if (v0Var.getDropDownViewTheme() == null) {
                        v0Var.a();
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f2727b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter != null && spinnerAdapter.hasStableIds()) {
                return true;
            }
            return false;
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            if (getCount() == 0) {
                return true;
            }
            return false;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f2727b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2726a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public class g extends m0 implements i {
        public CharSequence K;
        public ListAdapter L;
        public final Rect M;
        public int N;

        /* compiled from: AppCompatSpinner.java */
        /* loaded from: classes.dex */
        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                g gVar = g.this;
                w.this.setSelection(i10);
                if (w.this.getOnItemClickListener() != null) {
                    w.this.performItemClick(view, i10, gVar.L.getItemId(i10));
                }
                gVar.dismiss();
            }
        }

        /* compiled from: AppCompatSpinner.java */
        /* loaded from: classes.dex */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                boolean z10;
                g gVar = g.this;
                w wVar = w.this;
                gVar.getClass();
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                if (e0.g.b(wVar) && wVar.getGlobalVisibleRect(gVar.M)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    gVar.dismiss();
                } else {
                    gVar.s();
                    gVar.b();
                }
            }
        }

        /* compiled from: AppCompatSpinner.java */
        /* loaded from: classes.dex */
        public class c implements PopupWindow.OnDismissListener {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2730a;

            public c(b bVar) {
                this.f2730a = bVar;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f2730a);
                }
            }
        }

        public g(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10, 0);
            this.M = new Rect();
            this.f2648w = w.this;
            this.G = true;
            this.H.setFocusable(true);
            this.f2649x = new a();
        }

        @Override // androidx.appcompat.widget.w.i
        public final CharSequence f() {
            return this.K;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void j(CharSequence charSequence) {
            this.K = charSequence;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void m(int i10) {
            this.N = i10;
        }

        @Override // androidx.appcompat.widget.w.i
        public final void n(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean a10 = a();
            s();
            p pVar = this.H;
            pVar.setInputMethodMode(2);
            b();
            i0 i0Var = this.f2637c;
            i0Var.setChoiceMode(1);
            c.d(i0Var, i10);
            c.c(i0Var, i11);
            w wVar = w.this;
            int selectedItemPosition = wVar.getSelectedItemPosition();
            i0 i0Var2 = this.f2637c;
            if (a() && i0Var2 != null) {
                i0Var2.setListSelectionHidden(false);
                i0Var2.setSelection(selectedItemPosition);
                if (i0Var2.getChoiceMode() != 0) {
                    i0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (!a10 && (viewTreeObserver = wVar.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                pVar.setOnDismissListener(new c(bVar));
            }
        }

        @Override // androidx.appcompat.widget.m0, androidx.appcompat.widget.w.i
        public final void p(ListAdapter listAdapter) {
            super.p(listAdapter);
            this.L = listAdapter;
        }

        public final void s() {
            int i10;
            int i11;
            Drawable h = h();
            w wVar = w.this;
            if (h != null) {
                h.getPadding(wVar.f2720p);
                if (g1.a(wVar)) {
                    i10 = wVar.f2720p.right;
                } else {
                    i10 = -wVar.f2720p.left;
                }
            } else {
                Rect rect = wVar.f2720p;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = wVar.getPaddingLeft();
            int paddingRight = wVar.getPaddingRight();
            int width = wVar.getWidth();
            int i12 = wVar.f2719i;
            if (i12 == -2) {
                int a10 = wVar.a((SpinnerAdapter) this.L, h());
                int i13 = wVar.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = wVar.f2720p;
                int i14 = (i13 - rect2.left) - rect2.right;
                if (a10 > i14) {
                    a10 = i14;
                }
                r(Math.max(a10, (width - paddingLeft) - paddingRight));
            } else if (i12 == -1) {
                r((width - paddingLeft) - paddingRight);
            } else {
                r(i12);
            }
            if (g1.a(wVar)) {
                i11 = (((width - paddingRight) - this.f2639e) - this.N) + i10;
            } else {
                i11 = paddingLeft + this.N + i10;
            }
            this.f2640f = i11;
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public static class h extends View.BaseSavedState {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public boolean f2732a;

        /* compiled from: AppCompatSpinner.java */
        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<h> {
            @Override // android.os.Parcelable.Creator
            public final h createFromParcel(Parcel parcel) {
                return new h(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f2732a ? (byte) 1 : (byte) 0);
        }

        public h(Parcel parcel) {
            super(parcel);
            this.f2732a = parcel.readByte() != 0;
        }
    }

    /* compiled from: AppCompatSpinner.java */
    /* loaded from: classes.dex */
    public interface i {
        boolean a();

        int c();

        void dismiss();

        void e(int i10);

        CharSequence f();

        Drawable h();

        void j(CharSequence charSequence);

        void k(Drawable drawable);

        void l(int i10);

        void m(int i10);

        void n(int i10, int i11);

        int o();

        void p(ListAdapter listAdapter);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r5 == null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Exception e10;
        TypedArray typedArray;
        this.f2720p = new Rect();
        u0.a(this, getContext());
        int[] iArr = mp.t.V;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        this.f2713a = new androidx.appcompat.widget.e(this);
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f2714b = new m.c(context, resourceId);
        } else {
            this.f2714b = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            try {
                typedArray = context.obtainStyledAttributes(attributeSet, f2712q, i10, 0);
                try {
                    if (typedArray.hasValue(0)) {
                        i11 = typedArray.getInt(0, 0);
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e10);
                }
            } catch (Throwable th2) {
                th = th2;
                typedArray2 = typedArray;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e12) {
            e10 = e12;
            typedArray = null;
        } catch (Throwable th3) {
            th = th3;
            if (typedArray2 != null) {
            }
            throw th;
        }
        typedArray.recycle();
        if (i11 != 0) {
            if (i11 == 1) {
                g gVar = new g(this.f2714b, attributeSet, i10);
                z0 m4 = z0.m(this.f2714b, attributeSet, iArr, i10);
                this.f2719i = m4.f2766b.getLayoutDimension(3, -2);
                gVar.k(m4.e(1));
                gVar.K = obtainStyledAttributes.getString(2);
                m4.n();
                this.f2718f = gVar;
                this.f2715c = new v(this, this, gVar);
            }
        } else {
            e eVar = new e();
            this.f2718f = eVar;
            eVar.f2724c = obtainStyledAttributes.getString(2);
        }
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.uniqlo.sg.catalogue.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        obtainStyledAttributes.recycle();
        this.f2717e = true;
        SpinnerAdapter spinnerAdapter = this.f2716d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f2716d = null;
        }
        this.f2713a.d(attributeSet, i10);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable != null) {
            Rect rect = this.f2720p;
            drawable.getPadding(rect);
            return i11 + rect.left + rect.right;
        }
        return i11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        i iVar = this.f2718f;
        if (iVar != null) {
            return iVar.c();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        i iVar = this.f2718f;
        if (iVar != null) {
            return iVar.o();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f2718f != null) {
            return this.f2719i;
        }
        return super.getDropDownWidth();
    }

    public final i getInternalPopup() {
        return this.f2718f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        i iVar = this.f2718f;
        if (iVar != null) {
            return iVar.h();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f2714b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        i iVar = this.f2718f;
        if (iVar != null) {
            return iVar.f();
        }
        return super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.f2718f;
        if (iVar != null && iVar.a()) {
            iVar.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f2718f != null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        if (hVar.f2732a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new a());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        h hVar = new h(super.onSaveInstanceState());
        i iVar = this.f2718f;
        if (iVar != null && iVar.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        hVar.f2732a = z10;
        return hVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v vVar = this.f2715c;
        if (vVar != null && vVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        i iVar = this.f2718f;
        if (iVar != null) {
            if (!iVar.a()) {
                iVar.n(c.b(this), c.a(this));
                return true;
            }
            return true;
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        i iVar = this.f2718f;
        if (iVar != null) {
            iVar.m(i10);
            iVar.e(i10);
        } else {
            super.setDropDownHorizontalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        i iVar = this.f2718f;
        if (iVar != null) {
            iVar.l(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f2718f != null) {
            this.f2719i = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        i iVar = this.f2718f;
        if (iVar != null) {
            iVar.k(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(j.a.a(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        i iVar = this.f2718f;
        if (iVar != null) {
            iVar.j(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.f2713a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f2717e) {
            this.f2716d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        i iVar = this.f2718f;
        if (iVar != null) {
            Context context = this.f2714b;
            if (context == null) {
                context = getContext();
            }
            iVar.p(new f(spinnerAdapter, context.getTheme()));
        }
    }
}
