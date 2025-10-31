package com.google.android.material.datepicker;

import android.view.View;
import v0.v0;

/* compiled from: MaterialDatePicker.java */
/* loaded from: classes2.dex */
public final class s implements v0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9278c;

    public s(int i10, View view, int i11) {
        this.f9276a = i10;
        this.f9277b = view;
        this.f9278c = i11;
    }

    @Override // v0.u
    public final v0 b(View view, v0 v0Var) {
        int i10 = v0Var.a(7).f23015b;
        View view2 = this.f9277b;
        int i11 = this.f9276a;
        if (i11 >= 0) {
            view2.getLayoutParams().height = i11 + i10;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f9278c + i10, view2.getPaddingRight(), view2.getPaddingBottom());
        return v0Var;
    }
}
