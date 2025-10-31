package com.google.android.material.bottomsheet;

import android.view.View;
import com.google.android.material.bottomsheet.b;
import v0.u;
import v0.v0;

/* compiled from: BottomSheetDialog.java */
/* loaded from: classes2.dex */
public final class a implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f9074a;

    public a(b bVar) {
        this.f9074a = bVar;
    }

    @Override // v0.u
    public final v0 b(View view, v0 v0Var) {
        b bVar = this.f9074a;
        b.C0116b c0116b = bVar.u;
        if (c0116b != null) {
            bVar.f9075f.e0.remove(c0116b);
        }
        b.C0116b c0116b2 = new b.C0116b(bVar.f9078q, v0Var);
        bVar.u = c0116b2;
        c0116b2.e(bVar.getWindow());
        bVar.f9075f.x(bVar.u);
        return v0Var;
    }
}
