package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.t0;
import v0.x0;

/* compiled from: MaterialDatePicker.java */
/* loaded from: classes2.dex */
public final class r<S> extends androidx.fragment.app.n {
    public d<S> A0;
    public a0<S> B0;
    public com.google.android.material.datepicker.a C0;
    public f D0;
    public j<S> E0;
    public int F0;
    public CharSequence G0;
    public boolean H0;
    public int I0;
    public int J0;
    public CharSequence K0;
    public int L0;
    public CharSequence M0;
    public int N0;
    public CharSequence O0;
    public int P0;
    public CharSequence Q0;
    public TextView R0;
    public TextView S0;
    public CheckableImageButton T0;
    public ed.g U0;
    public Button V0;
    public boolean W0;
    public CharSequence X0;
    public CharSequence Y0;

    /* renamed from: v0, reason: collision with root package name */
    public final LinkedHashSet<t<? super S>> f9268v0 = new LinkedHashSet<>();

    /* renamed from: w0, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f9269w0 = new LinkedHashSet<>();

    /* renamed from: x0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f9270x0 = new LinkedHashSet<>();

    /* renamed from: y0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f9271y0 = new LinkedHashSet<>();

    /* renamed from: z0, reason: collision with root package name */
    public int f9272z0;

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            r rVar = r.this;
            Iterator<t<? super S>> it = rVar.f9268v0.iterator();
            while (it.hasNext()) {
                t<? super S> next = it.next();
                rVar.A0().Q();
                next.a();
            }
            rVar.u0(false, false);
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            r rVar = r.this;
            Iterator<View.OnClickListener> it = rVar.f9269w0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            rVar.u0(false, false);
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes2.dex */
    public class c extends z<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S s10) {
            r rVar = r.this;
            d<S> A0 = rVar.A0();
            rVar.u();
            String j10 = A0.j();
            TextView textView = rVar.S0;
            d<S> A02 = rVar.A0();
            rVar.g0();
            textView.setContentDescription(A02.N());
            rVar.S0.setText(j10);
            rVar.V0.setEnabled(rVar.A0().M());
        }
    }

    public static int B0(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar d5 = e0.d();
        d5.set(5, 1);
        Calendar c10 = e0.c(d5);
        c10.get(2);
        c10.get(1);
        int maximum = c10.getMaximum(7);
        c10.getActualMaximum(5);
        c10.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean C0(@NonNull Context context) {
        return D0(context, android.R.attr.windowFullscreen);
    }

    public static boolean D0(@NonNull Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(bd.b.c(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z10;
    }

    public final d<S> A0() {
        if (this.A0 == null) {
            this.A0 = (d) this.f3302i.getParcelable("DATE_SELECTOR_KEY");
        }
        return this.A0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.material.datepicker.u, androidx.fragment.app.Fragment] */
    public final void E0() {
        CharSequence charSequence;
        g0();
        int i10 = this.f9272z0;
        if (i10 == 0) {
            i10 = A0().J();
        }
        d<S> A0 = A0();
        com.google.android.material.datepicker.a aVar = this.C0;
        f fVar = this.D0;
        j<S> jVar = new j<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", A0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", fVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f9204d);
        jVar.k0(bundle);
        this.E0 = jVar;
        boolean z10 = true;
        if (this.I0 == 1) {
            d<S> A02 = A0();
            com.google.android.material.datepicker.a aVar2 = this.C0;
            ?? uVar = new u();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i10);
            bundle2.putParcelable("DATE_SELECTOR_KEY", A02);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            uVar.k0(bundle2);
            jVar = uVar;
        }
        this.B0 = jVar;
        TextView textView = this.R0;
        if (this.I0 == 1) {
            if (x().getConfiguration().orientation != 2) {
                z10 = false;
            }
            if (z10) {
                charSequence = this.Y0;
                textView.setText(charSequence);
                d<S> A03 = A0();
                u();
                String j10 = A03.j();
                TextView textView2 = this.S0;
                d<S> A04 = A0();
                g0();
                textView2.setContentDescription(A04.N());
                this.S0.setText(j10);
                h0 t7 = t();
                t7.getClass();
                androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(t7);
                aVar3.e(R.id.mtrl_calendar_frame, this.B0, null);
                aVar3.j();
                this.B0.s0(new c());
            }
        }
        charSequence = this.X0;
        textView.setText(charSequence);
        d<S> A032 = A0();
        u();
        String j102 = A032.j();
        TextView textView22 = this.S0;
        d<S> A042 = A0();
        g0();
        textView22.setContentDescription(A042.N());
        this.S0.setText(j102);
        h0 t72 = t();
        t72.getClass();
        androidx.fragment.app.a aVar32 = new androidx.fragment.app.a(t72);
        aVar32.e(R.id.mtrl_calendar_frame, this.B0, null);
        aVar32.j();
        this.B0.s0(new c());
    }

    public final void F0(@NonNull CheckableImageButton checkableImageButton) {
        String string;
        if (this.I0 == 1) {
            string = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            string = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.T0.setContentDescription(string);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            bundle = this.f3302i;
        }
        this.f9272z0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.A0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.C0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.D0 = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.F0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.G0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.I0 = bundle.getInt("INPUT_MODE_KEY");
        this.J0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.K0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.L0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.M0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.N0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.O0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.P0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.Q0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.G0;
        if (charSequence == null) {
            charSequence = g0().getResources().getText(this.F0);
        }
        this.X0 = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.Y0 = charSequence;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View M(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        boolean z10;
        if (this.H0) {
            i10 = R.layout.mtrl_picker_fullscreen;
        } else {
            i10 = R.layout.mtrl_picker_dialog;
        }
        View inflate = layoutInflater.inflate(i10, viewGroup);
        Context context = inflate.getContext();
        f fVar = this.D0;
        if (fVar != null) {
            fVar.getClass();
        }
        if (this.H0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(B0(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(B0(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.S0 = textView;
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        e0.g.f(textView, 1);
        this.T0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.R0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.T0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.T0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, j.a.a(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], j.a.a(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        CheckableImageButton checkableImageButton2 = this.T0;
        if (this.I0 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        checkableImageButton2.setChecked(z10);
        v0.e0.m(this.T0, null);
        F0(this.T0);
        this.T0.setOnClickListener(new f4.d(this, 5));
        this.V0 = (Button) inflate.findViewById(R.id.confirm_button);
        if (A0().M()) {
            this.V0.setEnabled(true);
        } else {
            this.V0.setEnabled(false);
        }
        this.V0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.K0;
        if (charSequence != null) {
            this.V0.setText(charSequence);
        } else {
            int i11 = this.J0;
            if (i11 != 0) {
                this.V0.setText(i11);
            }
        }
        CharSequence charSequence2 = this.M0;
        if (charSequence2 != null) {
            this.V0.setContentDescription(charSequence2);
        } else if (this.L0 != 0) {
            this.V0.setContentDescription(u().getResources().getText(this.L0));
        }
        this.V0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.O0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i12 = this.N0;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        CharSequence charSequence4 = this.Q0;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.P0 != 0) {
            button.setContentDescription(u().getResources().getText(this.P0));
        }
        button.setOnClickListener(new b());
        return inflate;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void W(@NonNull Bundle bundle) {
        v vVar;
        super.W(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f9272z0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.A0);
        a.b bVar = new a.b(this.C0);
        j<S> jVar = this.E0;
        v vVar2 = null;
        if (jVar == null) {
            vVar = null;
        } else {
            vVar = jVar.f9248k0;
        }
        if (vVar != null) {
            bVar.f9212c = Long.valueOf(vVar.f9287f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f9214e);
        v e10 = v.e(bVar.f9210a);
        v e11 = v.e(bVar.f9211b);
        a.c cVar = (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l10 = bVar.f9212c;
        if (l10 != null) {
            vVar2 = v.e(l10.longValue());
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(e10, e11, cVar, vVar2, bVar.f9213d));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.D0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.F0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.G0);
        bundle.putInt("INPUT_MODE_KEY", this.I0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.J0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.K0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.L0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.M0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.N0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.O0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.P0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.Q0);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        Integer num;
        boolean z10;
        boolean z11;
        x0.e cVar;
        x0.e cVar2;
        super.X();
        Window window = w0().getWindow();
        if (this.H0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.U0);
            if (!this.W0) {
                View findViewById = i0().findViewById(R.id.fullscreen_header);
                ColorStateList a10 = tc.a.a(findViewById.getBackground());
                if (a10 != null) {
                    num = Integer.valueOf(a10.getDefaultColor());
                } else {
                    num = null;
                }
                boolean z12 = false;
                if (num != null && num.intValue() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                int a11 = rc.a.a(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z10) {
                    num = Integer.valueOf(a11);
                }
                Integer valueOf = Integer.valueOf(a11);
                t0.a(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean c10 = rc.a.c(num.intValue());
                if (!rc.a.c(0) && !c10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                View decorView = window.getDecorView();
                if (Build.VERSION.SDK_INT >= 30) {
                    cVar = new x0.d(window);
                } else {
                    cVar = new x0.c(window, decorView);
                }
                cVar.c(z11);
                boolean c11 = rc.a.c(valueOf.intValue());
                if (rc.a.c(0) || c11) {
                    z12 = true;
                }
                View decorView2 = window.getDecorView();
                if (Build.VERSION.SDK_INT >= 30) {
                    cVar2 = new x0.d(window);
                } else {
                    cVar2 = new x0.c(window, decorView2);
                }
                cVar2.b(z12);
                s sVar = new s(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop());
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                e0.i.u(findViewById, sVar);
                this.W0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = x().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.U0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new sc.a(w0(), rect));
        }
        E0();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void Y() {
        this.B0.f9215f0.clear();
        super.Y();
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f9270x0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f9271y0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.O;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.n
    @NonNull
    public final Dialog v0(Bundle bundle) {
        Context g0 = g0();
        g0();
        int i10 = this.f9272z0;
        if (i10 == 0) {
            i10 = A0().J();
        }
        Dialog dialog = new Dialog(g0, i10);
        Context context = dialog.getContext();
        this.H0 = C0(context);
        this.U0 = new ed.g(context, null, R.attr.materialCalendarStyle, 2132018442);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, ac.g.C, R.attr.materialCalendarStyle, 2132018442);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.U0.i(context);
        this.U0.k(ColorStateList.valueOf(color));
        ed.g gVar = this.U0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        gVar.j(e0.i.i(decorView));
        return dialog;
    }
}
