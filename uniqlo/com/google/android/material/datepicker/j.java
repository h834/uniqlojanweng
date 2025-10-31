package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.r;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: MaterialCalendar.java */
/* loaded from: classes2.dex */
public final class j<S> extends a0<S> {

    /* renamed from: t0, reason: collision with root package name */
    public static final /* synthetic */ int f9244t0 = 0;
    public int g0;

    /* renamed from: h0, reason: collision with root package name */
    public com.google.android.material.datepicker.d<S> f9245h0;

    /* renamed from: i0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f9246i0;

    /* renamed from: j0, reason: collision with root package name */
    public f f9247j0;

    /* renamed from: k0, reason: collision with root package name */
    public v f9248k0;

    /* renamed from: l0, reason: collision with root package name */
    public d f9249l0;

    /* renamed from: m0, reason: collision with root package name */
    public com.google.android.material.datepicker.c f9250m0;

    /* renamed from: n0, reason: collision with root package name */
    public RecyclerView f9251n0;

    /* renamed from: o0, reason: collision with root package name */
    public RecyclerView f9252o0;

    /* renamed from: p0, reason: collision with root package name */
    public View f9253p0;

    /* renamed from: q0, reason: collision with root package name */
    public View f9254q0;

    /* renamed from: r0, reason: collision with root package name */
    public View f9255r0;

    /* renamed from: s0, reason: collision with root package name */
    public View f9256s0;

    /* compiled from: MaterialCalendar.java */
    /* loaded from: classes2.dex */
    public class a extends v0.a {
        @Override // v0.a
        public final void d(@NonNull w0.f fVar, View view) {
            View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
            AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCollectionInfo(null);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* loaded from: classes2.dex */
    public class b extends c0 {
        public final /* synthetic */ int M;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11) {
            super(i10);
            this.M = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void O0(@NonNull RecyclerView.a0 a0Var, @NonNull int[] iArr) {
            int i10 = this.M;
            j jVar = j.this;
            if (i10 == 0) {
                iArr[0] = jVar.f9252o0.getWidth();
                iArr[1] = jVar.f9252o0.getWidth();
            } else {
                iArr[0] = jVar.f9252o0.getHeight();
                iArr[1] = jVar.f9252o0.getHeight();
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* loaded from: classes2.dex */
    public class c implements e {
        public c() {
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* loaded from: classes2.dex */
    public enum d {
        DAY,
        YEAR
    }

    /* compiled from: MaterialCalendar.java */
    /* loaded from: classes2.dex */
    public interface e {
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            bundle = this.f3302i;
        }
        this.g0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f9245h0 = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f9246i0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9247j0 = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f9248k0 = (v) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View M(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        g gVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(u(), this.g0);
        this.f9250m0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        v vVar = this.f9246i0.f9201a;
        if (r.C0(contextThemeWrapper)) {
            i10 = R.layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R.layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View inflate = cloneInContext.inflate(i10, viewGroup, false);
        Resources resources = g0().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i12 = w.f9289i;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        v0.e0.m(gridView, new a());
        int i13 = this.f9246i0.f9205e;
        if (i13 > 0) {
            gVar = new g(i13);
        } else {
            gVar = new g();
        }
        gridView.setAdapter((ListAdapter) gVar);
        gridView.setNumColumns(vVar.f9285d);
        gridView.setEnabled(false);
        this.f9252o0 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        u();
        this.f9252o0.setLayoutManager(new b(i11, i11));
        this.f9252o0.setTag("MONTHS_VIEW_GROUP_TAG");
        y yVar = new y(contextThemeWrapper, this.f9245h0, this.f9246i0, this.f9247j0, new c());
        this.f9252o0.setAdapter(yVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f9251n0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f9251n0.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f9251n0.setAdapter(new g0(this));
            this.f9251n0.h(new l(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            v0.e0.m(materialButton, new m(this));
            View findViewById = inflate.findViewById(R.id.month_navigation_previous);
            this.f9253p0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(R.id.month_navigation_next);
            this.f9254q0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f9255r0 = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f9256s0 = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            u0(d.DAY);
            materialButton.setText(this.f9248k0.h());
            this.f9252o0.i(new n(this, yVar, materialButton));
            materialButton.setOnClickListener(new o(this));
            this.f9254q0.setOnClickListener(new p(this, yVar));
            this.f9253p0.setOnClickListener(new h(this, yVar));
        }
        if (!r.C0(contextThemeWrapper)) {
            new androidx.recyclerview.widget.x().a(this.f9252o0);
        }
        RecyclerView recyclerView2 = this.f9252o0;
        v vVar2 = this.f9248k0;
        v vVar3 = yVar.f9299d.f9201a;
        if (vVar3.f9282a instanceof GregorianCalendar) {
            recyclerView2.e0((vVar2.f9283b - vVar3.f9283b) + ((vVar2.f9284c - vVar3.f9284c) * 12));
            v0.e0.m(this.f9252o0, new k());
            return inflate;
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void W(@NonNull Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.g0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f9245h0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9246i0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f9247j0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f9248k0);
    }

    @Override // com.google.android.material.datepicker.a0
    public final boolean s0(@NonNull r.c cVar) {
        return super.s0(cVar);
    }

    public final void t0(v vVar) {
        boolean z10;
        v vVar2 = ((y) this.f9252o0.getAdapter()).f9299d.f9201a;
        Calendar calendar = vVar2.f9282a;
        if (calendar instanceof GregorianCalendar) {
            int i10 = vVar.f9284c;
            int i11 = vVar2.f9284c;
            int i12 = vVar.f9283b;
            int i13 = vVar2.f9283b;
            int i14 = (i12 - i13) + ((i10 - i11) * 12);
            v vVar3 = this.f9248k0;
            if (calendar instanceof GregorianCalendar) {
                int i15 = i14 - ((vVar3.f9283b - i13) + ((vVar3.f9284c - i11) * 12));
                boolean z11 = true;
                if (Math.abs(i15) > 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (i15 <= 0) {
                    z11 = false;
                }
                this.f9248k0 = vVar;
                if (z10 && z11) {
                    this.f9252o0.e0(i14 - 3);
                    this.f9252o0.post(new i(this, i14));
                    return;
                } else if (z10) {
                    this.f9252o0.e0(i14 + 3);
                    this.f9252o0.post(new i(this, i14));
                    return;
                } else {
                    this.f9252o0.post(new i(this, i14));
                    return;
                }
            }
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    public final void u0(d dVar) {
        this.f9249l0 = dVar;
        if (dVar == d.YEAR) {
            this.f9251n0.getLayoutManager().B0(this.f9248k0.f9284c - ((g0) this.f9251n0.getAdapter()).f9239d.f9246i0.f9201a.f9284c);
            this.f9255r0.setVisibility(0);
            this.f9256s0.setVisibility(8);
            this.f9253p0.setVisibility(8);
            this.f9254q0.setVisibility(8);
            return;
        }
        if (dVar == d.DAY) {
            this.f9255r0.setVisibility(8);
            this.f9256s0.setVisibility(0);
            this.f9253p0.setVisibility(0);
            this.f9254q0.setVisibility(0);
            t0(this.f9248k0);
        }
    }
}
