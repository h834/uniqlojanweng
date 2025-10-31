package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* compiled from: MaterialTextInputPicker.java */
/* loaded from: classes2.dex */
public final class u<S> extends a0<S> {
    public int g0;

    /* renamed from: h0, reason: collision with root package name */
    public d<S> f9279h0;

    /* renamed from: i0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f9280i0;

    /* compiled from: MaterialTextInputPicker.java */
    /* loaded from: classes2.dex */
    public class a extends z<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S s10) {
            Iterator<z<S>> it = u.this.f9215f0.iterator();
            while (it.hasNext()) {
                it.next().a(s10);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            bundle = this.f3302i;
        }
        this.g0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f9279h0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9280i0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View M(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(u(), this.g0));
        d<S> dVar = this.f9279h0;
        new a();
        return dVar.T();
    }

    @Override // androidx.fragment.app.Fragment
    public final void W(@NonNull Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.g0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9279h0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9280i0);
    }
}
