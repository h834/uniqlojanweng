package androidx.gridlayout.widget;

import android.view.View;
import androidx.gridlayout.widget.GridLayout;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: GridLayout.java */
/* loaded from: classes.dex */
public final class a extends GridLayout.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GridLayout.h f3673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GridLayout.h f3674b;

    public a(GridLayout.h hVar, GridLayout.h hVar2) {
        this.f3673a = hVar;
        this.f3674b = hVar2;
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final int a(View view, int i10, int i11) {
        GridLayout.h hVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        boolean z10 = true;
        if (e0.e.d(view) != 1) {
            z10 = false;
        }
        if (!z10) {
            hVar = this.f3673a;
        } else {
            hVar = this.f3674b;
        }
        return hVar.a(view, i10, i11);
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final String c() {
        return "SWITCHING[L:" + this.f3673a.c() + ", R:" + this.f3674b.c() + "]";
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final int d(View view, int i10) {
        GridLayout.h hVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        boolean z10 = true;
        if (e0.e.d(view) != 1) {
            z10 = false;
        }
        if (!z10) {
            hVar = this.f3673a;
        } else {
            hVar = this.f3674b;
        }
        return hVar.d(view, i10);
    }
}
